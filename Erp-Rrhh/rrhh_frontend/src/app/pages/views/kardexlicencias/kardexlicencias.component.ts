import { HttpEventType } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import {NgbDateStruct, NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import {catchError, tap} from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Empleado } from '../../../entities/empleado';
import { FilePersonal } from '../../../entities/filepersonal';
import { KardexLicencia } from '../../../entities/kardexlicencia';
import { KardexlicenciasService } from '../kardexlicencias/kardexlicencias.service';
import { LoginService } from '../login/login.service';
import {TipoPermisoService} from '../tipo-permiso/tipo-permiso.service';
import {TipoPermiso} from '../../../entities/TipoPermiso';
import {formatdatepicker, formatohora, mensajes} from '../../../config/constantes';
import {FilePersonalService} from '../filepersonal/file-personal.service';
import {PermisoService} from '../permiso/permiso.service';
import {Permiso} from '../../../entities/Permiso';


@Component({
  selector: 'app-kardexlicencias',
  templateUrl: './kardexlicencias.component.html',
  styleUrls: ['../../../components/paginador/paginador.component.css']
})
export class KardexlicenciasComponent implements OnInit {
	private host=`${environment.host}/api/licencia`;
  	tituloPanel: string = "KARDEX LICENCIAS";
	modalOptions: NgbModalOptions;

	nroIdUsuario:number;
	valorFechaInicio: Date = new Date();
	valorFechaTermino: Date = new Date();
	valorHoraInicio: string;
	valorHoraTermino: string;
	valorListaEstado: string;

	valorFechaInicioModal: Date = new Date();
	valorFechaTerminoModal: Date = new Date();
	valorHoraInicioModal: string;
	valorHoraTerminoModal: string;

	total:number;
	titulo: string;

	kardexlicencias :KardexLicencia[];
	kardexlicencia: KardexLicencia;
	plantillaKardexLicencia: KardexLicencia;

	filespersonal :FilePersonal[];
	filepersonal: FilePersonal;
	plantillaFilePersonal: FilePersonal;

	nuevo: Boolean;
	estadoBoton: boolean;
	permitirActualizar:boolean = false;
	habilitarBotonGuardar:boolean = false;

	/*******Para paginador*******/
	buscar:any;
	paginas: number[];
	botonActivoPaginador:number = 0;
	parametrosBusqueda:object = {};
	/****************************/

	archivoSeleccionado: File;
	progreso: number = 0;
	empleado: Empleado;
	rutaArchivoAdjunto: string = "";
	rutaImagen: string = "";

  tipoPermisos: TipoPermiso[];
  tipoPermiso: TipoPermiso;
  idTipoPermiso: number;
  mensajesError: object = {};
  motivo: string;
  permisos: Permiso[];

  constructor(
    private loginService: LoginService,
    private kardexlicenciasService: KardexlicenciasService,
    private router: Router,
    private ngModal: NgbModal,
    private paginadorService: PaginadorService,
    private tipoPermisoService: TipoPermisoService,
    private filePersonalService: FilePersonalService,
    private permisoService: PermisoService
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg'
    };
  }

  ngOnInit() {
    if (!this.loginService.isAuthenticated()) {
      this.router.navigate(['login']);
    }
    this.nroIdUsuario = this.loginService._usuario.idusuario;
    this.valorListaEstado = 'Todos';
    this.getUsuarioFilePersonal('idusuario', this.nroIdUsuario, 'busqueda', 0, true);
    this.getUsuarioLicencias('idusuario', this.nroIdUsuario, 'busqueda', 0, true);
    this.estadoBoton = true;

    this.rutaImagen = `${environment.host}/api/uploads/archivos/`;
    // this.getTipoPermisoById(1);
    this.getAllTipoPermisos();
    this.getFilePersonalUsurario(this.loginService.usuario.idusuario);
    this.getAllPermisosUsuario();
    this.motivo = '';
  }

  getFilePersonalUsurario(idUsuario: number) {
    this.filePersonalService.getFilePersonalUsuario(idUsuario).subscribe((data: FilePersonal) => {
      this.filepersonal = data[0];
    });
  }

  getTipoPermisoById(id: number) {
    this.tipoPermisoService.getTipoPermisoById(id).subscribe((data: TipoPermiso) => {
      this.tipoPermiso = data;
    });
  }

  getAllTipoPermisos() {
    this.tipoPermisoService.getAllTipoPermisos().subscribe((data: TipoPermiso[]) => {
      this.tipoPermisos =  data;
      console.log('data', data);
    });
  }

  getAllPermisosUsuario() {
    this.permisoService.listarPermisosUsuario('SOLICITADO', '2022-09-01', '2022-09-30', 3)
      .subscribe((data: Permiso[]) => {
        this.permisos = data;
      });
  }

	getUsuarioFilePersonal(clave, valor, disparador, pagina, ejecutarBusqueda){
		if(disparador == "paginador"){
			if (this.buscar == null || this.buscar === '' || this.buscar === undefined) {
			  	valor = '*';
			}else{
			  	valor = this.buscar;
			}
		}else{
			if (valor == null || valor === '' || valor === undefined) {
			  	valor = '*';
			}
		}

		if(disparador != "disparador"){
			this.parametrosBusqueda[clave] = valor;
		}

		if(ejecutarBusqueda == true){
			this.kardexlicenciasService.getFilePersonal(pagina, this.parametrosBusqueda)
			.pipe(
				tap(response => {
					(response.content as FilePersonal);
				})
			).subscribe(response => {
				this.filepersonal = response[0];

				if(this.filepersonal == undefined){
					swal.fire('File personal no encontrado', 'Por favor verifique que exista su file personal', 'error');
				}

				this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
				this.paginas = this.paginadorService.ordenarPaginador(pagina, response.totalPages);
				this.paginas.reverse();
			});
		}
	}

	/***************************************************************************/
	getUsuarioLicencias(clave, valor, disparador, pagina, ejecutarBusqueda){
		if(disparador == "paginador"){
			if (this.buscar == null || this.buscar === '' || this.buscar === undefined) {
			  	valor = '*';
			}else{
			  	valor = this.buscar;
			}
		}else{
			if (valor == null || valor === '' || valor === undefined) {
			  	valor = '*';
			}
		}

		if(disparador != "disparador"){
			this.parametrosBusqueda[clave] = valor;
		}

		if(ejecutarBusqueda == true){
			this.kardexlicenciasService.getLicencias(pagina, this.parametrosBusqueda)
			.pipe(
				tap(response => {
				(response.content as KardexLicencia[]).forEach(kermiso => {});
				})
			).subscribe(response => {
				this.kardexlicencias = response.content as KardexLicencia[];
				this.total = response.numberOfElements;

				this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
				this.paginas = this.paginadorService.ordenarPaginador(pagina, response.totalPages);
				this.paginas.reverse();
			});
		}
	}

	/***************************************************************************/

	getAllByEstado(valorListaEstado:string, idusuario:number){
		this.kardexlicenciasService.getAllPermisosByEstado(valorListaEstado, idusuario).subscribe((response)=>{
			this.kardexlicencias = response;
		  	this.total = response.length;
		});
	}

	seleccionarCampos(){
		let horas = document.getElementById("horas");

		if(this.kardexlicencia.concepto == "Matrimonio" || this.kardexlicencia.concepto == "Nacimiento de hijo" || this.kardexlicencia.concepto == "Fallecimiento"){
			horas.style.visibility = "hidden";
			horas.style.zIndex = "-1";

			this.valorHoraInicioModal = "00:00";
			this.valorHoraTerminoModal = "23:59";
		}else{
			horas.style.visibility = "visible";
			horas.style.zIndex = "0";
		}

		if(this.nuevo == true){
			this.resetCampos();
		}
	}

	vaciarCampos(){
		this.parametrosBusqueda["estado"] = "Todos";
		this.parametrosBusqueda["fechaInicio"] = undefined;
		this.parametrosBusqueda["fechaTermino"] = undefined;
		this.parametrosBusqueda["horaInicio"] = undefined;
		this.parametrosBusqueda["horaTermino"] = undefined;

		this.valorListaEstado = "Todos";
		this.valorFechaInicio = undefined;
		this.valorFechaTermino = undefined;
		this.valorHoraInicio = undefined;
		this.valorHoraTermino = undefined;

		this.getUsuarioLicencias('idusuario', this.nroIdUsuario, 'busqueda', 0, true);
	}

	resetCampos(){
		this.valorFechaInicioModal = undefined;
		this.valorFechaTerminoModal = undefined;
		this.valorHoraInicioModal = undefined;
		this.valorHoraTerminoModal = undefined;
		this.kardexlicencia.adjunto = "";
	}

  validar(restricciones) {
    console.log(restricciones);
    const { unidadTiempo } = restricciones;
    switch (unidadTiempo) {
      case 'DIAS':
        const fechaHoy = new Date('2022-09-17');

        break;
      case 'HORAS':
        console.log('horas');
        break;
    }
  }


  validarDatos(disparador) {
    const fechaHoy = new Date();
    const fecha1 = new Date(this.valorFechaInicioModal);
    const fecha2 = new Date(this.valorFechaTerminoModal);
    let auxHoraTermino = [];
    let auxHoraInicio = [];
    this.mensajesError = [];
    if (disparador === 'fechaInicio') {
      console.log('fechaInicio:', fecha1.getDate());
      if (fecha1.getDay() > 4) { // días hábiles
        this.mensajesError['dias_habiles'] = mensajes['dias_habiles'];
        this.valorFechaInicioModal = undefined;
        swal.fire('Solo días hábiles', mensajes['dias_habiles'], 'error');
      } else if (fecha1.getTime() < fechaHoy.getTime() - (24 * 60 * 60 * 1000) ) { // fecha elegida no sea anterior a la fecha actual
        this.valorFechaInicioModal = undefined;
        swal.fire('Fecha de inicio', mensajes['fecha_inicio'].anterior, 'error');
        this.mensajesError['fecha_inicio'] = mensajes['fecha_inicio'].anterior;
      }
    }
    if (disparador === 'fechaTermino') {
      console.log('fechaFin:', fecha2.getDate());
      if (fecha2.getDay() > 4) { // días hábiles
        this.mensajesError['dias_habiles'] = mensajes['dias_habiles'];
        this.valorFechaTerminoModal = undefined;
        swal.fire('Solo días hábiles', mensajes['dias_habiles'], 'error');
      }  else if (fecha2.getDate() < fecha1.getDate()) { // fecha_fin elegida no sea anterior a la fecha_inicio
        this.valorFechaTerminoModal = undefined;
        swal.fire('Fecha fin', mensajes['fecha_fin'].anterior, 'error');
        this.mensajesError['fecha_fin'] = mensajes['fecha_fin'].anterior;
      } else {
        if (fecha1.getDay() === 4) {
          const dias = (fecha2.getDate() - fecha1.getDate()) - 2;
          if (dias > this.tipoPermiso.cantidadMaxima) {
            console.log('resta:', (fecha2.getDate() - fecha1.getDate()));
            this.valorFechaTerminoModal = undefined;
            swal.fire('Fecha fin', mensajes['fecha_fin'].fecha_maxima, 'error');
            this.mensajesError['fecha_fin'] = mensajes['fecha_fin'].fecha_maxima;
          }
        } else {
          const dias = (fecha2.getDate() - fecha1.getDate());
          if (dias > this.tipoPermiso.cantidadMaxima) {
            this.valorFechaTerminoModal = undefined;
            swal.fire('Fecha fin', mensajes['fecha_fin'].fecha_maxima, 'error');
            this.mensajesError['fecha_fin'] = mensajes['fecha_fin'].fecha_maxima;
          }
        }
      }
    }
    if (disparador === 'horaInicio') {
      // auxHoraInicio = this.valorHoraInicioModal.split(':');
      /*const horaInicio = this.valorHoraInicioModal;
      console.log('horaInicio', horaInicio);*/
    }
    if (disparador === 'horaTermino') {
      auxHoraTermino = this.valorHoraTerminoModal.split(':');
      auxHoraInicio = this.valorHoraInicioModal.split(':');
      console.log('horaInicioParse', parseInt(auxHoraInicio[0], 0));
      const horas = parseInt(auxHoraTermino[0], 0) - parseInt(auxHoraInicio[0], 0);
      console.log('horas....', horas);
      if (horas === this.tipoPermiso.cantidadMaxima) {
        if (parseInt(auxHoraTermino[1], 0) > 0) {
          this.mensajesError['hora_termino'] = mensajes['hora_termino'].hora_maxima;
          swal.fire('Horas permitidas', mensajes['hora_termino'].hora_maxima, 'error');
          this.valorHoraTerminoModal = undefined;
        } else {
          if (horas > this.tipoPermiso.cantidadMaxima) {
            this.mensajesError['hora_termino'] = mensajes['hora_termino'].hora_maxima;
            swal.fire('Horas permitidas', mensajes['hora_termino'].hora_maxima, 'error');
            this.valorHoraTerminoModal = undefined;
          }
        }
      } else if (horas > this.tipoPermiso.cantidadMaxima) {
        this.mensajesError['hora_termino'] = mensajes['hora_termino'].hora_maxima;
        swal.fire('Horas permitidas', mensajes['hora_termino'].hora_maxima, 'error');
        this.valorHoraTerminoModal = undefined;
      }
    }
  }

  guardar() {
    const dataEnviar: Permiso = {
      concepto: this.tipoPermiso.tipoPermiso,
      motivo: this.motivo,
      fechaInicio: this.valorFechaInicioModal,
      fechaTermino: this.valorFechaTerminoModal,
      horaInicio: this.valorHoraInicioModal,
      horaTermino: this.valorHoraTerminoModal,
      estadoJustificacion: 'SOLICITADO',
      filePersonal: this.filepersonal,
      tipoPermiso: this.tipoPermiso,
      fechaSolicitud: undefined,
      idJustificacion: null
    };
    console.log('dataEnviar:', dataEnviar);
    this.permisoService.createPermiso(dataEnviar).subscribe((data: Permiso) => {
      swal.fire({
        title: 'Nuevo Registro',
        html: `<b>Permiso</b>: Se ha creado correctamente en la Base de Datos`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.close();
        this.getAllPermisosUsuario();
      });
    });
  }

  validarTiempoLicencia(disparador) {
    let contadorDiasHabiles = 0;

    const fechaHoy = new Date();
    const fecha1 = new Date(this.valorFechaInicioModal);
    const fecha2 = new Date(this.valorFechaTerminoModal);
    console.table(fechaHoy.getTime());

    ///////////////////////////////////////////////////////
    if (disparador === 'fechaInicio') {
      if (fecha1.getDay() > 4) {
        this.valorFechaInicioModal = undefined;
        this.valorFechaTerminoModal = undefined;
        swal.fire('Solo días hábiles', 'La fecha elegida debe ser un dia hábil', 'error');
      } else {
        if (fecha1.getTime() < fechaHoy.getTime() - (24 * 60 * 60 * 1000)) {
          this.valorFechaInicioModal = undefined;
          swal.fire('Fecha de inicio', 'La fecha elegida debe ser igual o mayor a la fecha actual', 'error');
        } else {
          if (this.kardexlicencia.concepto === 'Matrimonio' || this.kardexlicencia.concepto === 'Nacimiento de hijo' || this.kardexlicencia.concepto === 'Fallecimiento') {

          } else if (this.kardexlicencia.concepto === 'Cumpleaños') {
            this.valorFechaTerminoModal = this.valorFechaInicioModal;
          } else {

          }
        }
      }
    } else if (disparador == 'fechaTermino') {
      if (fecha2.getDay() > 4) {
        if (this.kardexlicencia.concepto == 'Matrimonio' || this.kardexlicencia.concepto == 'Nacimiento de hijo' || this.kardexlicencia.concepto == 'Fallecimiento') {
          this.valorFechaTerminoModal = undefined;
        } else if (this.kardexlicencia.concepto == 'Cumpleaños') {
          this.valorFechaTerminoModal = this.valorFechaInicioModal;
        } else {
          this.valorFechaTerminoModal = undefined;
        }

        swal.fire('Solo días hábiles', 'La fecha elegida debe ser un dia hábil', 'error');
      } else {
        if (fecha2.getTime() < fecha1.getTime() - (24 * 60 * 60 * 1000)) {
          this.valorFechaInicioModal = undefined;
          swal.fire('Fecha actual o posterior', 'La fecha elegida debe ser igual o mayor a la fecha de inicio', 'error');
        } else {
          /********************************************************************/
          if (this.kardexlicencia.concepto == 'Matrimonio' || this.kardexlicencia.concepto == 'Nacimiento de hijo' || this.kardexlicencia.concepto == 'Fallecimiento') {
            var diferenciaDias = fecha2.getDate() - fecha1.getDate();

            for (let i = 0; i < diferenciaDias; i++) {
              var resultado = new Date(this.valorFechaInicioModal);
              resultado.setDate(resultado.getDate() + i);

              if (resultado.getDay() <= 4) {
                contadorDiasHabiles++;
              }

              if (contadorDiasHabiles > 2) {
                this.valorFechaTerminoModal = undefined;
                swal.fire('Límite de días hábiles', 'El período no debe exceder los 3 días hábiles posterior a la fecha inicial', 'error');
                break;
              }
            }
          } else if (this.kardexlicencia.concepto == 'Cumpleaños') {
            if (fecha2.getDate() != fecha1.getDate() || fecha2.getMonth() + 1 != fecha1.getMonth() + 1 || fecha2.getFullYear() != fecha1.getFullYear()) {
              this.valorFechaTerminoModal = undefined;
              swal.fire('Fecha inválida', 'La fecha elegida debe ser un dia hábil igual a la fecha inicial', 'error');
            }
          } else {
          }
          /*******************************************************************/
        }
      }
    } else if (disparador == 'horaInicio') {
      if (this.kardexlicencia.concepto == 'Matrimonio' || this.kardexlicencia.concepto == 'Nacimiento de hijo' || this.kardexlicencia.concepto == 'Fallecimiento') {
      } else if (this.kardexlicencia.concepto == 'Cumpleaños') {
        let auxHoraTermino = [];
        auxHoraTermino = this.valorHoraInicioModal.split(':');

        let str = (parseInt(auxHoraTermino[0]) + 4) + ':' + auxHoraTermino[1];
        this.valorHoraTerminoModal = str;
      } else {
      }
    } else if (disparador == 'horaTermino') {
      if (this.kardexlicencia.concepto == 'Matrimonio' || this.kardexlicencia.concepto == 'Nacimiento de hijo' || this.kardexlicencia.concepto == 'Fallecimiento') {
      } else if (this.kardexlicencia.concepto == 'Cumpleaños') {
        let auxHoraTermino = [];
        auxHoraTermino = this.valorHoraTerminoModal.split(':');

        let str = (parseInt(auxHoraTermino[0]) + 4) + ':' + auxHoraTermino[1];
        this.valorHoraTerminoModal = str;
      } else {
      }
    }
    ///////////////////////////////////////////////////////

    this.habilitarDeshabilitarGuardar();
  }

	habilitarDeshabilitarGuardar(){
		if(this.kardexlicencia.concepto == "Matrimonio" || this.kardexlicencia.concepto == "Nacimiento de hijo" || this.kardexlicencia.concepto == "Fallecimiento"){
			if(this.valorFechaInicioModal && this.valorFechaTerminoModal){
				this.habilitarBotonGuardar = true;
			}else{
				this.habilitarBotonGuardar = false;
			}
		}else{
			if(this.valorFechaInicioModal && this.valorFechaTerminoModal && this.valorHoraInicioModal && this.valorHoraTerminoModal){
				this.habilitarBotonGuardar = true;
			}else{
				this.habilitarBotonGuardar = false;
			}
		}
	}

	seleccionarArchivo(event) {
		this.archivoSeleccionado = event.target.files[0];
		this.kardexlicencia.adjunto = this.archivoSeleccionado.name;
	}

	subirArchivo() {
		if (!this.archivoSeleccionado) {
			swal.fire('Error Upload', 'Debe Seleccionar un archivo', 'error');
			this.rutaArchivoAdjunto = "";
			this.create();
		} else {
			this.kardexlicenciasService.subirArchivo(this.archivoSeleccionado)
			.subscribe(event => {
				try{
					if (event.type === HttpEventType.UploadProgress) {
						this.progreso = Math.round((event.loaded / event.total) * 100);
					} else if (event.type === HttpEventType.Response) {
						let response: any = event.body;
						this.rutaArchivoAdjunto = response.mensaje;

						swal.fire('El archivo se ha subido completamente!', response.mensaje, 'success');
						this.create();
					}
				}catch(err){
					// Ignorar
				}
			});
		}
	}

	create(): void {
		if ( this.estadoBoton == true){
			this.estadoBoton = false;

			var hoy = new Date();
			var dd = hoy.getDate();
			var mm = hoy.getMonth() + 1;
			var aaaa = hoy.getFullYear();

			if(this.valorHoraInicioModal == null){
				this.valorHoraInicioModal = "00:00";
			}

			if(this.valorHoraTerminoModal == null){
				this.valorHoraTerminoModal = "23:59";
			}

			//this.kardexlicencia["fechaSolicitud"] = aaaa + "-" + mm + "-" + dd;
			this.kardexlicencia["fechaInicio"] = this.valorFechaInicioModal;
			this.kardexlicencia["fechaTermino"] = this.valorFechaTerminoModal;
			this.kardexlicencia["horaInicio"] = this.valorHoraInicioModal;
			this.kardexlicencia["horaTermino"] = this.valorHoraTerminoModal;
			this.kardexlicencia["estadoJustificacion"] = "Solicitado";
			this.kardexlicencia["filePersonal"] = this.filepersonal;
			this.kardexlicencia["adjunto"] = this.rutaArchivoAdjunto;

			if(this.archivoSeleccionado){
				this.kardexlicencia["mimeTypeAdjunto"] = this.archivoSeleccionado.type;
			}else{
				this.kardexlicencia["mimeTypeAdjunto"] = "";
			}
      console.log(this.kardexlicencia);
			this.kardexlicenciasService.createKardexLicencia(this.kardexlicencia)
			.subscribe((response) => {
				this.close();
				swal.fire({
					title: 'Nuevo Registro',
					html:
					`<b>Permiso</b>: ${response.mensaje}`,
					icon: 'success',
					confirmButtonColor: '#3085d6',
					confirmButtonText: 'Si'
				})
				.then((result) => {
					if (result.value) {
						this.estadoBoton = true;
					}
				});
				this.getUsuarioLicencias('idusuario', this.nroIdUsuario, 'busqueda', 0, true);
			});
		}

	}

	update(): void {
		this.kardexlicencia["fechaInicio"] = this.valorFechaInicioModal;
		this.kardexlicencia["fechaTermino"] = this.valorFechaTerminoModal;
		this.kardexlicencia["horaInicio"] = this.valorHoraInicioModal;
		this.kardexlicencia["horaTermino"] = this.valorHoraTerminoModal;
		this.kardexlicencia["estadoJustificacion"] = "Solicitado";
		this.kardexlicencia["filePersonal"] = this.filepersonal;
		this.kardexlicencia["adjunto"] = this.rutaArchivoAdjunto;

		this.kardexlicenciasService.updateKardexLicencia(this.kardexlicencia)
		.subscribe((response) => {
			this.close();
			swal.fire('Actualizacion', `<b>Permiso</b> : ${response.mensaje}`, 'success');
			this.getUsuarioLicencias('idusuario', this.nroIdUsuario, 'busqueda', 0, true);
		});
	}

	delete(kardexlicencia) {
		swal.fire({
			title: 'Estás seguro?',
			text: '¡No podrás revertir esto!',
			icon: 'warning',
			showCancelButton: true,
			confirmButtonColor: '#00acac',
			cancelButtonColor: '#d33',
			confirmButtonText: 'Si, elimínalo!'
		})
		.then((result) => {
			if (result.value) {
			this.kardexlicenciasService.deleteKardexLicencia(kardexlicencia.idJustificacion, kardexlicencia)
			.subscribe((response) => {
				swal.fire('Eliminado!', `${response.mensaje}`, 'success');
				this.getUsuarioLicencias('idusuario', this.nroIdUsuario, 'busqueda', 0, true);
			});
			}
		});
	}

  amKardexlicencias(kardexlicencia, am) {
    this.ngModal.open(am, this.modalOptions);
    if (kardexlicencia !== undefined) {
      this.titulo = 'Edicion de Licencia';

      this.kardexlicencia = kardexlicencia;

      this.valorFechaInicioModal = this.kardexlicencia['fechaInicio'];
      this.valorFechaTerminoModal = this.kardexlicencia['fechaTermino'];
      this.valorHoraInicioModal = this.kardexlicencia['horaInicio'];
      this.valorHoraTerminoModal = this.kardexlicencia['horaTermino'];

      this.seleccionarCampos();
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Licencia';
      this.kardexlicencia = new KardexLicencia();
      this.nuevo = true;
      this.resetCampos();
    }
  }

	close(): void {
		this.ngModal.dismissAll();
	}
}
