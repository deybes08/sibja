import {HttpEventType} from '@angular/common/http';
import {Component, OnInit} from '@angular/core';
import {Router} from '@angular/router';
import {NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import {tap} from 'rxjs/operators';
import swal from 'sweetalert2';
import {environment} from '../../../../environments/environment';
import {PaginadorService} from '../../../components/paginador/paginador.service';
import {Empleado} from '../../../entities/empleado';
import {FilePersonal} from '../../../entities/filepersonal';
// import {KardexlicenciasService} from './kardexlicencias.service';
import {LoginService} from '../login/login.service';
import {TipoPermisoService} from '../tipo-permiso/tipo-permiso.service';
import {TipoPermiso} from '../../../entities/TipoPermiso';
import {mensajes} from '../../../config/constantes';
import {FilePersonalService} from '../filepersonal/file-personal.service';
import {PermisoService} from '../permiso/permiso.service';
import {Permiso} from '../../../entities/Permiso';
import {ParametrosBusquesdaPermisos, TipoEstado} from '../../../parametros/ParametrosBusquesdaPermisos';
import {Provincia} from '../../../entities/Provincia';


@Component({
  selector: 'app-kardexlicencias',
  templateUrl: './kardexlicencias.component.html',
  styleUrls: []
})
export class KardexlicenciasComponent implements OnInit {

  private host = `${environment.host}/api/licencia`;
  tituloPanel: string;
  modalOptions: NgbModalOptions;
  valorFechaInicioModal: Date = new Date();
  valorFechaTerminoModal: Date = new Date();
  valorHoraInicioModal: string;
  valorHoraTerminoModal: string;
  total: number;
  titulo: string;
  filespersonal: FilePersonal[];
  filepersonal: FilePersonal;
  nuevo: Boolean;
  estadoBoton: boolean;
  empleado: Empleado;
  rutaArchivoAdjunto: string = '';
  rutaImagen: string = '';

  tipoPermisos: TipoPermiso[];
  tipoPermiso: TipoPermiso;
  mensajesError: object = {};
  motivo: string;
  permisos: Permiso[];
  permiso: Permiso;
  parametrosBusqueda: ParametrosBusquesdaPermisos;
  cargando: boolean;
  idJustificacion: number;
  fechaSolicitud: Date;
  pFechas: boolean;

  /********** paginador **************/
  itemsPage: number;
  currenPage: number;
  totalElements: number;
  totalPages: number;
  pagina: number;
  buscar: string;
  pageSize: number;

  constructor(
    private loginService: LoginService,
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
    this.tituloPanel = 'PERMISOS SOLICITADOS';
    this.parametrosBusqueda = new ParametrosBusquesdaPermisos(TipoEstado.TODOS, '2022-01-01', '2022-09-20',
      '08:00', '16:30', this.loginService.usuario.idusuario);
    this.pagina = 0;
    this.cargando = false;
    this.rutaImagen = `${environment.host}/api/uploads/archivos/`;
    this.getAllTipoPermisos();
    this.getFilePersonalUsurario(this.loginService.usuario.idusuario);
    this.getAllPermisosUsuario(this.parametrosBusqueda);
    this.motivo = '';
    this.pFechas = true;
  }

  // Obtener el file personal del usuario logueado
  getFilePersonalUsurario(idUsuario: number) {
    this.filePersonalService.getFilePersonalUsuario(idUsuario).subscribe((data: FilePersonal) => {
      this.filepersonal = data[0];
    });
  }

  // Recupera todos los tipos de permisos
  getAllTipoPermisos() {
    this.tipoPermisoService.getAllTipoPermisos().subscribe((data: TipoPermiso[]) => {
      this.tipoPermisos =  data;
      console.log('data', data);
    });
  }

  // Lista todos los permisos solicitados por el usuario logueado
  getAllPermisosUsuario(parametros: ParametrosBusquesdaPermisos) {
    const { estado, fechaInicio, fechaFin, horaInicio, horaFin, idusuario } = parametros;
    const _estado = estado === TipoEstado.TODOS ? '*' : estado;
    this.cargando = true;
    this.permisoService.listarPermisosUsuario(this.pagina, _estado, fechaInicio, fechaFin, idusuario)
      .pipe(
        tap(response => {
          (response.content as Permiso[]).forEach(permiso => {});
        })
      ).subscribe((data) => {
        this.permisos = data.content as Permiso[];
        this.total = data.totalElements;
        this.itemsPage = data.pageable.pageSize;
        this.currenPage = data.pageable.pageNumber + 1;
        this.totalElements = data.totalElements;
        this.totalPages = data.totalPages;
        this.cargando = false;
      });
  }

  cambioPagina(event) {
    this.pagina = event - 1;
    this.getAllPermisosUsuario(this.parametrosBusqueda);
  }

  buscarRegistros(parametros: ParametrosBusquesdaPermisos) {
   this.getAllPermisosUsuario(parametros);
  }

  vaciarCampos() {
    this.parametrosBusqueda.estado = TipoEstado.TODOS;
    this.parametrosBusqueda.fechaInicio = '2022-01-01';
    this.parametrosBusqueda.fechaFin = '2022-09-20';
    this.parametrosBusqueda.horaInicio = '08:00';
    this.parametrosBusqueda.horaFin = '14:30';

    this.getAllPermisosUsuario(this.parametrosBusqueda);
  }

  obtenerRegistro(permiso: Permiso) {
    console.log('permiso: ', permiso);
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

  guardarPermiso() {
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
        this.getAllPermisosUsuario(this.parametrosBusqueda);
      });
    });
  }

  editarPermiso() {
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
      fechaSolicitud: this.fechaSolicitud,
      idJustificacion: this.idJustificacion
    };
    console.log('dataEnviar:', dataEnviar);
    this.permisoService.updatePermiso(dataEnviar).subscribe((data: Permiso) => {
      swal.fire({
        title: 'Editar Registro',
        html: `<b>Permiso</b>: Se ha actualizado correctamente en la Base de Datos`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.close();
        this.getAllPermisosUsuario(this.parametrosBusqueda);
      });
    });
  }

  cambiar(uniTiempo: string) {
    if (uniTiempo === 'DIAS') {
      this.valorHoraInicioModal = undefined;
      this.valorHoraTerminoModal = undefined;
    } else {
      this.valorFechaInicioModal = undefined;
      this.valorFechaTerminoModal = undefined;
    }
  }

  amPermisos(permiso: Permiso, am) {
    this.ngModal.open(am, this.modalOptions);
    console.log('permiso:', permiso);
    if (permiso !== undefined) {
      this.titulo = 'Editar solicitud de permiso';
      this.permiso = permiso;
      this.tipoPermiso = permiso.tipoPermiso;
      this.valorFechaInicioModal = permiso.fechaInicio;
      this.valorFechaTerminoModal = permiso.fechaTermino;
      this.valorHoraInicioModal = permiso.horaInicio;
      this.valorHoraTerminoModal = permiso.horaTermino;
      this.idJustificacion = permiso.idJustificacion;
      this.fechaSolicitud = permiso.fechaSolicitud;
      this.motivo =  permiso.motivo;
      this.nuevo = false;
      console.log('TipoPermiso:', permiso.tipoPermiso);

      // this.getAllTipoPermisos();
      // this.kardexlicencia = kardexlicencia;

      /*this.valorFechaInicioModal = this.kardexlicencia['fechaInicio'];
      this.valorFechaTerminoModal = this.kardexlicencia['fechaTermino'];
      this.valorHoraInicioModal = this.kardexlicencia['horaInicio'];
      this.valorHoraTerminoModal = this.kardexlicencia['horaTermino'];

      this.seleccionarCampos();
      this.nuevo = false;*/
    } else {
      this.nuevo = true;
      this.titulo = 'Nuevo solicitud de permiso';
      this.permiso = undefined;
      this.tipoPermiso = undefined;
      this.valorFechaInicioModal = undefined;
      this.valorFechaTerminoModal = undefined;
      this.valorHoraInicioModal = undefined;
      this.valorHoraTerminoModal = undefined;
      this.idJustificacion = undefined;
      this.fechaSolicitud = undefined;
      this.motivo =  '';
      /*this.kardexlicencia = new KardexLicencia();
      this.nuevo = true;
      this.resetCampos();*/
    }
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  compararTipoPermiso(o1: TipoPermiso, o2: TipoPermiso): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idLimitePermitido === o2.idLimitePermitido;
  }
}
