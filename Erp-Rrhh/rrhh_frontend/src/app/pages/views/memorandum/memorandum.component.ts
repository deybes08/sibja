import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Params } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import {delay, finalize, tap} from 'rxjs/operators';
import { CondicionLaboral } from '../../../entities/condicionlaboral';
import { Empleado } from '../../../entities/empleado';
import { FilePersonal } from '../../../entities/filepersonal';
import { Memorandum } from '../../../entities/memorandum';
import { TipoMemorandum } from '../../../entities/tipomemorandum';
import { CondicionlaboralService } from '../condicionlaboral/condicionlaboral.service';
import { EmpleadoService } from '../empleado/empleado.service';
import { TipomemorandumService } from '../tipomemorandum/tipomemorandum.service';
import { MemorandumService } from './memorandum.service';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { OrganigramaDetalle } from '../../../entities/organigramadetalle';
import { MemorandumDesigancion } from '../../../entities/MemorandumDesigancion';
import { DepartamentoService } from '../departamento/departamento.service';
import { ProvinciaService } from '../provincia/provincia.service';
import { Departamento } from '../../../entities/departamento';
import { InfraestructuraService } from '../infraestructura/infraestructura.service';
import { Infraestructura } from '../../../entities/infraestructura';
import { MunicipioService } from '../municipio/municipio.service';
import { Provincia } from '../../../entities/Provincia';
import { Municipio } from '../../../entities/Municipio';
import { AsignacionMunicipio } from '../../../entities/AsignacionMunicipio';
import {catchError} from 'rxjs/operators';
import {throwError} from 'rxjs';
import { ReporteKardexMunicipioService } from '../reporte-kadex-municipio/reporte-kardex-municipio.service';
import {getArchivoTamanioUnidad, getTamanioArchivo, validarTipoArchivo} from '../experiencia-laboral/CalculosUploadFile';
import {HttpEventType} from '@angular/common/http';
import {Location} from '@angular/common';

@Component({
  selector: 'app-memorandum',
  templateUrl: './memorandum.component.html',
  styleUrls: ['memorandum.component.css'],
  styles: [`nz-select {
    width: 100%;
  }`]
})
export class MemorandumComponent implements OnInit {

  empleado: Empleado = new Empleado;

  filePersonal: FilePersonal;
  condicionLaboral: CondicionLaboral;
  tipoMemorandums: TipoMemorandum[];
  tipoMemorandum: TipoMemorandum ;
  memorandums: Memorandum[];
  memorandum: Memorandum;
  memorandumsDesignacion: MemorandumDesigancion[];
  memorandumDesignacion: MemorandumDesigancion;
  contratoInformacion: CondicionLaboral;
  plantaInformacion: CondicionLaboral;
  itemInformacion: OrganigramaDetalle;
  infraestructuras: Infraestructura[];
  departamentos: Departamento[];
  provincias: Provincia[];
  municipios: Municipio[];
  departamento: Departamento;
  provincia: Provincia;
  municipio: Municipio = new Municipio();
  asignacionesMemorandum: AsignacionMunicipio[];
  asignacionMunicipio: AsignacionMunicipio;

  tituloPanel: string = "MEMORAMDUMS";
  total: number = 0;
  titulo: string;
  ruta: string;
  verContrato: Boolean = false;
  verItem: Boolean = false;
  verInactivo: Boolean = false;
  verMemorandumsDesignacion: Boolean = false;
  verMemorandums: Boolean = false;
  modalOptions: NgbModalOptions;
  modalOptionsAsignar: NgbModalOptions;
  modalOptionsReporteAsignar: NgbModalOptions;
  modalOptionsPdf: NgbModalOptions;
  cargandoReporte: Boolean = false;
  tituloReporte: string = 'Reporte de kardex de asignacion de municipios';
  tipo: string;
  rutaMemorandum = '/memorandum';

  rutaImagen: string = `${environment.host}/api/uploads/img/`;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;

  buscar:string;
  estado:string;
  pageSize:number;
  /*****************************/
  editarMemorandum : Boolean= false;
  reporteUrl:string;
  cargando: boolean;

  /*********** Cargar Archivos **************/
  modalUploadOptions: NgbModalOptions;
  progreso: number;
  archivos: any[] = [];
  idMemorandum: number;
  estaDesabilitado: boolean;
  smsArchivoNoValido: string;
  rutaArchivosMemorandum = '/gestorarchivosmemorandum';

  habilitarBotonNuevoMemorandum: boolean;
  nzDrawer: boolean;

  constructor(
    private empleadoService: EmpleadoService,
    private activateRoute: ActivatedRoute,
    private condicionLaboralService: CondicionlaboralService,
    private tipoMemorandumService: TipomemorandumService,
    private memorandumService: MemorandumService,
    private ngModal: NgbModal,
    private departamentoService: DepartamentoService,
    private infraestructuraService: InfraestructuraService,
    private provinciaService: ProvinciaService,
    private municipioService: MunicipioService,
    private reporteKardexMunicipioService: ReporteKardexMunicipioService
  ) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };

    this.modalOptionsAsignar = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg'
    }
    this.modalOptionsReporteAsignar = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl'
    }
    this.modalOptionsPdf = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: 'xl'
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
    this.nzDrawer = false;
    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.tipo = params.tipo;
        this.getEmpleado(params.idempleado);

        if(params.tipo === 'administrativo') {
          this.getAllTipoMemorandumsAdministrativo();
        } else if (params.tipo === 'medico') {
          this.getAllTipoMemorandums();
        }
      }
    );

    this.ruta = '/filepersonal';
    this.buscar = '';
    this.getInfraestruturasActivas();
  }

  getAllTipoMemorandums() {
    this.tipoMemorandumService.getAllTipoMemorandum()
      .subscribe((response) => {
        this.tipoMemorandums = response;
      });
  }

  getAllTipoMemorandumsAdministrativo() {
    this.tipoMemorandumService.getAllTipoMemorandumAdministrativo()
      .subscribe((response) => {
        this.tipoMemorandums = response;
      });
  }

  getEmpleado(idempleado) {
    this.empleadoService.getEmpleado(idempleado).subscribe((response) => {
      this.empleado = response;

      this.condicionLaboralService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
        this.getCondicionLaboral();
        this.getAllMemorandums(this.filePersonal.idFilePersonal);
      });
    });
  }

  getAllMemorandums(idFile: number) {
    this.memorandumService.getAllMemorandumsByIdFilePersonal(idFile).subscribe((data) => {
      this.habilitarBotonNuevoMemorandum = data.some(memo => memo.cerrado === false);
    });
  }
  
  getCondicionLaboral() {
    this.condicionLaboralService.getCondicionLaboral(this.filePersonal).subscribe((condicionlaboral) => {
      this.condicionLaboral = condicionlaboral;

      if( this.condicionLaboral !== null ) {
        if( this.condicionLaboral.tipo == 'CONTRATO') {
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
                .subscribe((response) => {
                  this.itemInformacion = response;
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

  getTipoListaMemorandums() {
    if( this.tipoMemorandum.idTipoMemorandum == 1 || this.tipoMemorandum.idTipoMemorandum == 4 || this.tipoMemorandum.idTipoMemorandum == 5 ) {
      this.getMemorandumsDesignacion();
      this.verDataMemorandumsDesignacion();
    } else {
      this.getMemorandums();
      this.verDataMemorandums();
    }
  }

  getMemorandums() {
    this.memorandumService.getMemorandumByTipoMemorandum(
      this.pagina,
      this.tipoMemorandum.idTipoMemorandum,
      this.filePersonal.idFilePersonal,
      this.buscar == '' ? '*' : this.buscar,
    )
      .pipe(
        tap(response => {
          (response.content as Memorandum[]).forEach(memorandum => {});
        })
      ).subscribe(response => {
      this.memorandums = response.content as Memorandum[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  getMemorandumsDesignacion() {
    this.memorandumService.getMemorandumDesignacionByTipoMemorandum(
      this.pagina,
      this.tipoMemorandum.idTipoMemorandum,
      this.filePersonal.idFilePersonal,
      this.buscar == '' ? '*' : this.buscar,
    )
      .pipe(
        tap(response => {
          (response.content as MemorandumDesigancion[]).forEach(memorandumDesignacion => {});
        })
      ).subscribe(response => {
      this.memorandumsDesignacion = response.content as MemorandumDesigancion[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  create(): void {
    this.memorandum.tipoMemorandum = this.tipoMemorandum;
    this.memorandum.condicionLaboral = this.condicionLaboral;
    this.memorandum.empleado = this.empleado;

    this.memorandumService.createMemorandum(this.memorandum)
      .subscribe((response) => {
        this.ngModal.dismissAll();
        this.getMemorandums();
        swal.fire('Nuevo Registro', `<b>${response.memorandum.nroMemorandum}</b> : ${response.mensaje}`, 'success');
      });
  }

  amMemorandum(memorandum, am) {
    if ( this.condicionLaboral !== null ) {
      this.memorandum = memorandum;
      this.ngModal.open(am, this.modalOptions);
      this.titulo = `Nuevo Memorandum - ${this.tipoMemorandum.descripcion}`;
      this.memorandum = new Memorandum();
    } else {
      swal.fire('Alerta', `<b>No puede realizar un registro, por que no tiene un Item o contrato VIGENTE</b>`, 'warning');
    }
  }

  amMemorandumDesignacion(memorandumDesignacion, amMemorandumDesignacion) {
    if ( this.condicionLaboral !== null ) {
      if(memorandumDesignacion!=undefined){
        this.editarMemorandum = true;
        this.memorandumDesignacion = memorandumDesignacion;

        this.ngModal.open(amMemorandumDesignacion, this.modalOptions);
        this.titulo = `Editar Memorandum - ${this.tipoMemorandum.descripcion}`;
        this.memorandum = new Memorandum();
      }else{
        this.editarMemorandum = false;
        this.memorandumDesignacion = new MemorandumDesigancion();
        this.ngModal.open(amMemorandumDesignacion, this.modalOptions);
        this.titulo = `Nuevo Memorandum - ${this.tipoMemorandum.descripcion}`;
        this.memorandum = new Memorandum();
      }

    } else {
      swal.fire('Alerta', `<b>No puede realizar un registro, por que no tiene un Item o contrato VIGENTE</b>`, 'warning');
    }
  }

  getAllDepartamentosActivos(id) {
    this.departamentoService.getAllDepartamentosInfraestructura(id)
    .subscribe((response) => {
      this.departamentos = response;
      this.departamento= response[0];
      this.getMunicipiosDisponiblesForAsignacion();
    });
  }

  getAllProvinciasByDepartamentoActivos() {
    this.provincias = [];
    this.municipios = [];
    this.provinciaService.getAllProvinciasActivos(this.departamento)
      .subscribe((response) => {
        this.provincias = response;
        this.provincia= response[0];
        this.getMunicipiosDisponiblesForAsignacion();
      });
  }

  getMunicipiosDisponiblesForAsignacion() {
    this.municipios = [];
    this.municipio = new Municipio();
    this.municipioService.getAllMunicipiosLibres(this.memorandumDesignacion, this.departamento)
    .subscribe((response) => {
      this.municipios = response;
      this.municipio= response[0];
    });
  }

  getInfraestruturasActivas() {
    this.infraestructuraService.getAllInfraestructura()
      .subscribe((response) => {
        this.infraestructuras = response;
        this.total = response.length;
      })
  }

  verDataMemorandums(){
    this.verMemorandums = true;
    this.verMemorandumsDesignacion = false;
  }

  verDataMemorandumsDesignacion() {
    this.verMemorandums = false;
    this.verMemorandumsDesignacion = true;
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getMemorandums();
  };

  compararInfraestructura(o1: Infraestructura, o2: Infraestructura): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idInfraestructura === o2.idInfraestructura;
  }

  createMemorandumDesignacion(): void {
    this.memorandumDesignacion.tipoMemorandum = this.tipoMemorandum;
    this.memorandumDesignacion.condicionLaboral = this.condicionLaboral;
    this.memorandumDesignacion.empleado = this.empleado;

    this.memorandumService.createMemorandumDesignacion(this.memorandumDesignacion)
      .subscribe((response) => {
        this.ngModal.dismissAll();
        this.getTipoListaMemorandums();
        this.getAllMemorandums(this.filePersonal.idFilePersonal);
        swal.fire('Nuevo Registro', `<b>${response.memorandumDesignacion.nroMemorandum}</b> : ${response.mensaje}`, 'success');
      });
  }

  updateMemorandumDesignacion(): void {
    this.memorandumDesignacion.tipoMemorandum = this.tipoMemorandum;
    this.memorandumDesignacion.condicionLaboral = this.condicionLaboral;
    this.memorandumDesignacion.empleado = this.empleado;

    this.memorandumService.createMemorandumDesignacion(this.memorandumDesignacion)
      .subscribe((response) => {
        this.ngModal.dismissAll();
        this.getTipoListaMemorandums();
        swal.fire('Registro editado', `<b>${response.memorandumDesignacion.nroMemorandum}</b> : ${response.mensaje}`, 'success');
      });
  }

  designacionMunicipio(memorandumDesignacion, asignar) {
    if ( this.condicionLaboral !== null ) {

      this.getAllDepartamentosActivos(memorandumDesignacion.infraestructura.idInfraestructura);

      this.memorandumDesignacion = memorandumDesignacion;
      this.ngModal.open(asignar, this.modalOptionsAsignar);
      this.titulo = 'Asignación de Municipios';
      this.getMunicipiosByMemorandum();
    } else {
      swal.fire('Alerta', `<b>No puede realizar un registro, por que no tiene un Item o contrato VIGENTE</b>`, 'warning');
    }
  }

  getMunicipiosByMemorandum() {
    this.memorandumService.getAllMuncicipiosAsignadosByMemorandum(this.memorandumDesignacion)
      .subscribe((response) => {
        this.asignacionesMemorandum = response;
      });
  }

  createAsignacionMunicipio(): void {
    this.asignacionMunicipio = new AsignacionMunicipio();
    this.asignacionMunicipio.memorandumDesignacion = this.memorandumDesignacion;
    this.asignacionMunicipio.activo = true;

    this.asignacionMunicipio.municipio = this.municipio;

    this.memorandumService.createAsignacionMunicipio(this.asignacionMunicipio)
      .subscribe((response) => {

        this.getMunicipiosDisponiblesForAsignacion();
        this.getMunicipiosByMemorandum();
        swal.fire('Nuevo Registro', `<b>${this.asignacionMunicipio.municipio.descripcion}</b> : ${response.mensaje}`, 'success');
      });
  }

  darBaja(asignacionMunicipio) {
    swal.fire({
      title: 'Estás seguro?',
      text: `Los centros de salud asignados al municipio: ${asignacionMunicipio.municipio.descripcion} también serán dados de baja.`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Baja!'
    })
      .then((result) => {
        if (result.value) {
          asignacionMunicipio.activo = false;
          this.memorandumService.updateAsignacionMunicipio(asignacionMunicipio)
            .subscribe((response) => {
              this.getMunicipiosByMemorandum();
              swal.fire('La baja fue exitosa!', `${response.mensaje}`, 'success');
            });
        }
      });
  }

  darAlta(asignacionMunicipio) {
    swal.fire({
      title: 'Estás seguro?',
      text: `¡Daras de alta el centro salud: ${asignacionMunicipio.municipio.descripcion}!`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
      .then((result) => {
        if (result.value) {
          asignacionMunicipio.activo = true;
          this.memorandumService.updateAsignacionMunicipio(asignacionMunicipio)
            .subscribe((response) => {
              this.getMunicipiosByMemorandum();
              swal.fire('La alta fue exitosa!', `${response.mensaje}`, 'success');
            });
        }
      });
  }

  close(): void {
    this.departamento= new Departamento();
    this.provincia= new Provincia();
    this.municipio= new Municipio();
    this.ngModal.dismissAll();
  }

  reporte(memorandumDesignacion, reporteAsignar){
    this.ngModal.open(reporteAsignar, this.modalOptionsReporteAsignar);
    this.titulo = 'Reporte de Asignación de Municipios';

    this.cargando = true;
    this.memorandumService.getReporteAsignacion(memorandumDesignacion.idMemorandum ).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/pdf'});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporte();
    });

  }

  visualizarReporte() {
    const reporte = document.createElement('embed');
    reporte.setAttribute('style', 'display:block;');
    reporte.src = this.reporteUrl;
    reporte.type = 'application/pdf';
    reporte.width = '100%';
    reporte.height = '600px';
    document.getElementById('pdfvizualizador').appendChild(reporte);
  }

  getCargarReporte(mPdf) {
    this.ngModal.open(mPdf, this.modalOptionsPdf);
    this.cargandoReporte = true;
    this.deletehijo();
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteKardexAsignacionMunicipio();
  }

  getReporteKardexAsignacionMunicipio() {

    this.reporteKardexMunicipioService.postReporteEscalaSalarialPdf(this.empleado.idpersona).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargandoReporte = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/pdf'});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargandoReporte = false;
      this.visualizarReporte();
    });
  }

  closeReporteModal(): void {
    this.ngModal.dismissAll();
  }

  cerrarMemo(){
    swal.fire({
      title: 'Estás seguro?',
      text: `Si el memorandum se cierra, no podrá editarlo, ni agregar municipios`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, cerrar memorandum'
    })
    .then((result) => {
      if (result.value) {
        this.memorandumService.cerrarAsignacionMunicipio(this.memorandumDesignacion.idMemorandum)
        .subscribe((response) => {
          this.getMunicipiosByMemorandum();
          this.getTipoListaMemorandums();
          this.getAllMemorandums(this.filePersonal.idFilePersonal);
          swal.fire('La alta fue exitosa!', `${response.mensaje}`, 'success');
        });
      }
    });
    this.close();
  }


  /****** METODOS PARA CARGA DE ARCHIVOS ******/
  modalUpload (memorandumDesignacion: any, subirArchivo) {
    this.ngModal.open(subirArchivo, this.modalUploadOptions);
    this.idMemorandum =  memorandumDesignacion.idMemorandum;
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
    this.memorandumService.subirRespaldo(this.archivos[0].archivo, this.idMemorandum).pipe(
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

  cancelarTodasLasCargas() {
    this.archivos.splice(0, this.archivos.length);
    this.smsArchivoNoValido = '';
  }
}
