import {Component, OnInit} from '@angular/core';
import {Empleado} from '../../../entities/empleado';
import {EmpleadoService} from '../empleado/empleado.service';
import {environment} from '../../../../environments/environment';
import {ActivatedRoute, Params} from '@angular/router';
import {CondicionlaboralService} from '../condicionlaboral/condicionlaboral.service';
import {FilePersonal} from '../../../entities/filepersonal';
import {CondicionLaboral} from '../../../entities/condicionlaboral';
import {OrganigramaDetalle} from '../../../entities/organigramadetalle';
import {delay, finalize, map, tap} from 'rxjs/operators';
import {ExperienciaLaboralService} from './experiencia-laboral.service';
import {ExperienciaLaboral} from '../../../entities/ExperienciaLaboral';
import {NgbDate, NgbDateStruct, NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import {InstitucionService} from '../institucion/institucion.service';
import {Institucion} from '../../../entities/institucion';
import {formatdatepicker} from '../../../config/constantes';
import swal from 'sweetalert2';
import {HttpEventType} from '@angular/common/http';
import {getArchivoTamanioUnidad, getTamanioArchivo, validarTipoArchivo} from './CalculosUploadFile';
import {ReferenciaPersonalService} from './referencia-personal/referencia-personal.service';
import {ReferenciaPersonal} from '../../../entities/ReferenciaPersonal';
import {Opciones} from '../../../components/cabecera-perfil/Opciones';

@Component({
  selector: 'app-experiencia-laboral',
  templateUrl: './experiencia-laboral.component.html',
  styleUrls: ['experiencia-laboral.component.css'],
  styles: [`nz-select {
    width: 100%;
  }`]
})
export class ExperienciaLaboralComponent implements OnInit {

  tituloPanel: string;
  experienciaLaboral: ExperienciaLaboral;
  experienciaLaborales: ExperienciaLaboral[];
  instituciones: Institucion[];
  empleado: Empleado = new Empleado();
  rutaImagen: string;
  filePersonal: FilePersonal;
  condicionLaboral: CondicionLaboral;
  contratoInformacion: CondicionLaboral;
  plantaInformacion: CondicionLaboral;
  verContrato: Boolean = false;
  verItem: Boolean = false;
  verInactivo: Boolean = false;
  itemInformacion: OrganigramaDetalle;
  rutaImagenDefault: string;
  modalOptions: NgbModalOptions;
  titulomodal: string;
  nuevo: boolean;
  valorFechaInicioModal: NgbDateStruct;
  valorFechaTerminoModal: NgbDateStruct;
  tipo: string;

  ruta: String = '/filepersonal';
  rutaCas: string = '/cas';
  rutaTitulo: string = '/titulo';
  rutaCurso: string = '/curso';
  rutaExperienciaLaboral:  string = '/experiencialaboral';
  rutaDocumento: string = '/documento';
  rutaArchivos: string = '/gestorarchivos';
  botonVerReferencias: boolean[];
  referencias: ReferenciaPersonal[];

  /*******Para paginador*******/
  itemsPage: number;
  currenPage: number;
  totalElements: number;
  totalPages: number;
  pagina: number;
  total: number;

  buscar: string;
  estado: string;
  pageSize: number;
  /*****************************/

  /*********** Cargar Archivos **************/
  modalUploadOptions: NgbModalOptions;
  progreso: number;
  archivos: any[] = [];
  idExperienciaLaboral: number;
  cargando: boolean;
  estaDesabilitado: boolean;
  smsArchivoNoValido: string;

  opciones: Opciones[];

  constructor(
    private activateRoute: ActivatedRoute,
    private empleadoService: EmpleadoService,
    private condicionLaboralService: CondicionlaboralService,
    private experienciaLaboralSerivice: ExperienciaLaboralService,
    private ngModal: NgbModal,
    private institucionService: InstitucionService,
    private _referenciaPersonalService: ReferenciaPersonalService
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg',
      centered: true
    };

    this.modalUploadOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      centered: true,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.tipo = params.tipo;
      }
    );

    this.tituloPanel = 'EXPERIENCIA LABORAL';
    this.rutaImagen = `${environment.host}/api/uploads/img/`;
    this.rutaImagenDefault = `${environment.host}/image/user.png`;
    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.getEmpleado(params.idempleado);
      }
    );
    this.pagina = 0;
    this.buscar = '';
    this.cargando = false;
    this.progreso = 0;
    this.estaDesabilitado = false;
    this.smsArchivoNoValido = '';
    this.botonVerReferencias = [false];
    this.getAllInstituciones();
    if (this.tipo === 'administrativo') {
      this.opciones = [
        {nombre: 'TITULOS', ruta: this.rutaTitulo, activo: false},
        {nombre: 'CURSOS', ruta: this.rutaCurso, activo: false},
        {nombre: 'EXPERIENCIA LABORAL', ruta: this.rutaExperienciaLaboral, activo: true},
        {nombre: 'REQUISITOS', ruta: this.rutaDocumento, activo: false},
        {nombre: 'GESTOR ARCHIVOS', ruta: this.rutaArchivos, activo: false}
      ];
    } else {
      this.opciones = [
        {nombre: 'TITULOS', ruta: this.rutaTitulo, activo: false},
        {nombre: 'CURSOS', ruta: this.rutaCurso, activo: false},
        {nombre: 'CAS', ruta: this.rutaCas, activo: false},
        {nombre: 'EXPERIENCIA LABORAL', ruta: this.rutaExperienciaLaboral, activo: true},
        {nombre: 'REQUISITOS', ruta: this.rutaDocumento, activo: false},
        {nombre: 'GESTOR ARCHIVOS', ruta: this.rutaArchivos, activo: false}
      ];
    }
  }

  getAllInstituciones() {
    this.institucionService.getAllInstitucion()
      .subscribe((response) => {
        this.instituciones = response;
      });
  }

  getEmpleado(idempleado) {
    this.empleadoService.getEmpleado(idempleado).subscribe((response) => {
      this.empleado = response;
      this.condicionLaboralService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
        this.getCondicionLaboral();
        this.getBuscarExperienciaLaboral();
      });
    });
  }

  getCondicionLaboral() {
    this.condicionLaboralService.getCondicionLaboral(this.filePersonal).subscribe((condicionlaboral) => {
      this.condicionLaboral = condicionlaboral;

      if( this.condicionLaboral !== null ) {
        if( this.condicionLaboral.tipo === 'CONTRATO') {
          this.condicionLaboralService.getCondicionLaboralVigente(this.condicionLaboral)
            .subscribe((response) => {
              this.contratoInformacion = response;
              this.verContrato = true;
              this.verItem = false;
              this.verInactivo = false;
            });
        } else {
          this.condicionLaboralService.getCondicionLaboralVigente(this.condicionLaboral)
            .subscribe((response) => {
              this.plantaInformacion = response;

              this.condicionLaboralService.getDetalleOrganigramaById(this.plantaInformacion.organigramaDetalle.idorganigramadetalle)
                .subscribe((resp) => {
                  this.itemInformacion = resp;
                  this.verContrato = false;
                  this.verItem = true;
                  this.verInactivo = false;
                });
            });
        }
      } else {
        this.verContrato = false;
        this.verItem = false;
        this.verInactivo = true;
      }
    });
  }

  getBuscarExperienciaLaboral() {
    this.experienciaLaboralSerivice.buscarExperienciaLaboral(
      this.pagina,
      this.filePersonal.idFilePersonal,
      this.buscar === '' ? '*' : this.buscar
    ).pipe(
        tap((response) => {
          (response.content as ExperienciaLaboral[]).forEach((experiencia) => {});
        })
      )
      .subscribe((response) => {
        this.experienciaLaborales = response.content as ExperienciaLaboral[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber + 1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }

  amExperienciaLaboral(experienciaLaboral: ExperienciaLaboral, am) {
    this.ngModal.open(am, this.modalOptions);
    if (experienciaLaboral !== undefined) {
      this.titulomodal = 'Editar Experiencia Laboral';
      this.experienciaLaboral = experienciaLaboral;
      this.nuevo = false;
      const fechaIni = new Date(experienciaLaboral.fechaInicio);
      const fechaFin = new Date(experienciaLaboral.fechaConclusion);
      this.valorFechaInicioModal = new NgbDate(fechaIni.getFullYear(), fechaIni.getMonth() + 1, fechaIni.getDate() + 1);
      this.valorFechaTerminoModal = new NgbDate(fechaFin.getFullYear(), fechaFin.getMonth() + 1, fechaFin.getDate() + 1);
    } else {
      this.titulomodal = 'Nueva Experiencia Laboral';
      this.experienciaLaboral = new ExperienciaLaboral();
      this.nuevo = true;
    }
  }

  guardarRegistro(experienciaLaboral: ExperienciaLaboral) {
    const fechaIni: Date = new Date(Date.parse(formatdatepicker(this.valorFechaInicioModal)));
    const fechaFin: Date = new Date(Date.parse(formatdatepicker(this.valorFechaTerminoModal)));
    const dataEnviar: ExperienciaLaboral = {
      nombreCargo: experienciaLaboral.nombreCargo,
      institucion: experienciaLaboral.institucion,
      filePersonal: this.filePersonal,
      folio: experienciaLaboral.folio,
      fechaInicio: fechaIni,
      fechaConclusion: fechaFin,
      duracionContrato: experienciaLaboral.duracionContrato,
      descripcion: experienciaLaboral.descripcion
    };

    this.experienciaLaboralSerivice.create(dataEnviar).subscribe((data: ExperienciaLaboral) => {
      swal.fire({
        title: 'Nuevo Registro',
        html: `<b>Experiencia Laboral</b>: Se ha creado correctamente en la Base de Datos`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.close();
        this.getBuscarExperienciaLaboral();
      });
    });
  }

  editarRegistro(experienciaLaboral: ExperienciaLaboral) {
    const fechaIni: Date = new Date(Date.parse(formatdatepicker(this.valorFechaInicioModal)));
    const fechaFin: Date = new Date(Date.parse(formatdatepicker(this.valorFechaTerminoModal)));
    const dataEnviar: ExperienciaLaboral = {
      nombreCargo: experienciaLaboral.nombreCargo,
      institucion: experienciaLaboral.institucion,
      filePersonal: this.filePersonal,
      folio: experienciaLaboral.folio,
      fechaInicio: fechaIni,
      fechaConclusion: fechaFin,
      duracionContrato: experienciaLaboral.duracionContrato,
      descripcion: experienciaLaboral.descripcion,
      rutaResplado: experienciaLaboral.rutaResplado
    };
    this.experienciaLaboralSerivice.update(experienciaLaboral.idExperienciaLaboral, dataEnviar).subscribe((data: ExperienciaLaboral) => {
      swal.fire({
        title: 'Editar Registro',
        html: `<b>Experiencia Laboral</b>: Se ha actualizado correctamente en la Base de Datos`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.close();
        this.getBuscarExperienciaLaboral();
      });
    });
  }

  eliminarRegistro(experiencia: ExperienciaLaboral) {
    swal.fire({
      title: 'Esta seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, eliminalo!'
    }).then((result) => {
      if (result.value) {
        this.experienciaLaboralSerivice.delete(experiencia.idExperienciaLaboral).subscribe((data) => {
          swal.fire('Eliminado!', `${data.mensaje}`, 'success');
          // this._referenciaPersonalService.delete(experiencia.referenciaPersonal[0].idReferenciaPersonal).subscribe(() => {});
          this.getBuscarExperienciaLaboral();
        });
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event - 1;
    this.getBuscarExperienciaLaboral();
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  compararInstitucion(o1: Institucion, o2: Institucion): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined ? false : o1.idInstitucion === o2.idInstitucion;
  }

  /******** METODOS PARA SUBIR ARCHIVOS *******/
  modalUpload (experienciaLaboral: ExperienciaLaboral, subirArchivo) {
    this.ngModal.open(subirArchivo, this.modalUploadOptions);
    this.idExperienciaLaboral =  experienciaLaboral.idExperienciaLaboral;
    this.archivos = [];
    this.progreso = 0;
    this.estaDesabilitado = false;
    this.smsArchivoNoValido = '';
  }

  seleccionarArchivo(event) {
    this.smsArchivoNoValido = '';
    const reader = new FileReader();
    if (event.target.files && event.target.files.length) {
      if (!validarTipoArchivo(event.target.files[0])) {
        this.smsArchivoNoValido = 'El tipo de archivo no esta permitido';
        // return;
      }
      const { name, size, type } = event.target.files[0];
      const [file] = event.target.files;
      reader.readAsDataURL(file);
      reader.onload = () => {
        this.archivos.push({
          nombre: name,
          tamanio: getTamanioArchivo(size) + ' ' + getArchivoTamanioUnidad(size),
          tipo: type,
          progreso: 0,
          img: this.smsArchivoNoValido.length > 0 ? '' :  reader.result as string,
          archivo: event.target.files[0],
          error: this.smsArchivoNoValido
        });
      };
    }
  }

  iniciarCarga() {
    this.cargando = true;
    this.estaDesabilitado = true;
    this.experienciaLaboralSerivice.subirRespaldo(this.archivos[0].archivo, this.idExperienciaLaboral).pipe(
      delay(2000),
      finalize(() => {
        // Do some work after complete...
        this.cargando = false;
        // this.archivos = [];
        // this.idExperienciaLaboral = null;
        // this.progreso = 0;
        // this.getBuscarExperienciaLaboral();
      })
    )
      .subscribe((event) => {
        if (event.type === HttpEventType.UploadProgress) {
          this.progreso = Math.round((event.loaded / event.total) * 100);
        } else if (event.type === HttpEventType.Response) {
          const response: any = event.body;
          // this.ngModal.dismissAll();
          swal.fire(
            'El archivo se subio correctamente',
            `<b>mensaje</b> : ${response.mensaje}`,
            'success'
          ).then(() => this.ngModal.dismissAll());
        }
      });
  }

  cancelarCarga(index: number) {
    this.archivos.splice(index, 1);
    this.progreso = 0;
    this.smsArchivoNoValido = '';
  }

  cancelarTodasLasCargar() {
    this.archivos.splice(0, this.archivos.length);
    this.smsArchivoNoValido = '';
  }

  getReferencias(id: number) {
    this.referencias = [];
    this._referenciaPersonalService.findByIdExperienciaLaboral(id).subscribe((data: ReferenciaPersonal[]) => {
      this.referencias = data;
    });
  }
}
