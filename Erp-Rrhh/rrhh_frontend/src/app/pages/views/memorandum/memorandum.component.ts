import {Component, OnInit} from '@angular/core';
import {ActivatedRoute, Params} from '@angular/router';
import {NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import {delay, finalize, tap} from 'rxjs/operators';
import {CondicionLaboral} from '../../../entities/condicionlaboral';
import {Empleado} from '../../../entities/empleado';
import {FilePersonal} from '../../../entities/filepersonal';
import {Memorandum} from '../../../entities/memorandum';
import {TipoMemorandum} from '../../../entities/tipomemorandum';
import {CondicionlaboralService} from '../condicionlaboral/condicionlaboral.service';
import {EmpleadoService} from '../empleado/empleado.service';
import {TipomemorandumService} from '../tipomemorandum/tipomemorandum.service';
import {MemorandumService} from './memorandum.service';
import swal from 'sweetalert2';
import {environment} from '../../../../environments/environment';
import {OrganigramaDetalle} from '../../../entities/organigramadetalle';
import {MemorandumDesigancion} from '../../../entities/MemorandumDesigancion';
import {DepartamentoService} from '../departamento/departamento.service';
import {ProvinciaService} from '../provincia/provincia.service';
import {Departamento} from '../../../entities/departamento';
import {InfraestructuraService} from '../infraestructura/infraestructura.service';
import {Infraestructura} from '../../../entities/infraestructura';
import {MunicipioService} from '../municipio/municipio.service';
import {Provincia} from '../../../entities/Provincia';
import {Municipio} from '../../../entities/Municipio';
import {AsignacionMunicipio} from '../../../entities/AsignacionMunicipio';
import {catchError} from 'rxjs/operators';
import {throwError} from 'rxjs';
import {ReporteKardexMunicipioService} from '../reporte-kadex-municipio/reporte-kardex-municipio.service';
import {getArchivoTamanioUnidad, getTamanioArchivo, validarTipoArchivo} from '../experiencia-laboral/CalculosUploadFile';
import {HttpEventType} from '@angular/common/http';
import {Location} from '@angular/common';
import {Opciones} from '../../../components/cabecera-perfil/Opciones';
import { UnidadOrganizacionalService } from '../unidad-organizacional/unidad-organizacional.service';
import { UnidadOrganizacional } from '../../../entities/unidadorganizacional';
import { OrganigramaDetalleService } from '../organigrama-detalle/organigrama-detalle.service';
import { ItemMunicipio } from '../../../entities/ItemMunicipio';
import { ItemMunicipioService } from '../item-municipio/item-municipio.service';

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
  tipoMemorandum: TipoMemorandum;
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
  unidadOrganizacional: UnidadOrganizacional;
  unidadesOrganizacionales: UnidadOrganizacional[];
  unidadOrganizacionalSeleccionado: UnidadOrganizacional;
  orgranigramaDetalle: OrganigramaDetalle;
  itemMunicipio: ItemMunicipio;
  asignacionMunicipioActivos: AsignacionMunicipio[];

  total: number = 0;
  titulo: string;
  verContrato: Boolean = false;
  verItem: Boolean = false;
  verInactivo: Boolean = false;
  modalOptions: NgbModalOptions;
  modalOptionsAsignar: NgbModalOptions;
  modalOptionsReporteAsignar: NgbModalOptions;
  modalOptionsPdf: NgbModalOptions;
  cargandoReporte: Boolean = false;
  tituloReporte: string = 'Reporte de kardex de asignacion de municipios';
  tipo: string;
  rutaMemorandum = '/memorandum';
  rutaMemorandumOtros = '/memorandumotros';

  rutaImagen: string = `${environment.host}/api/uploads/img/`;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;
  verCampoFechaFin: boolean = false;

  /*******Para paginador*******/
  itemsPage: number;
  currenPage: number;
  totalElements: number;
  totalPages: number;
  pagina: number = 0;

  buscar: string;
  estado: string;
  pageSize: number;
  /*****************************/
  editarMemorandum: Boolean = false;
  reporteUrl: string;
  cargando: boolean;

  /*********** Cargar Archivos **************/
  modalUploadOptions: NgbModalOptions;
  progreso: number;
  archivos: any[] = [];
  idMemorandum: number;
  estaDesabilitado: boolean;
  smsArchivoNoValido: string;
  rutaArchivosMemorandum = '/gestorarchivosmemorandum';
  archivo:File;

  habilitarBotonNuevoMemorandum: boolean;
  opciones: Opciones[];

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
    private reporteKardexMunicipioService: ReporteKardexMunicipioService,
    private unidadOrganizacionalService: UnidadOrganizacionalService,
    private organigramaDetaleService: OrganigramaDetalleService,
    private itemMunicipioServicie: ItemMunicipioService
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };

    this.modalOptionsAsignar = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg'
    };
    this.modalOptionsReporteAsignar = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl'
    };
    this.modalOptionsPdf = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl'
    };
    this.modalUploadOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg'
    };
  }

  ngOnInit() {
    this.activateRoute.params.subscribe(
      (params: Params) => {
        this.tipo = params.tipo;
        this.getEmpleado(params.idempleado);
      }
    );
    this.getAllTipoMemorandumsGrupoTrue();

    this.buscar = '';
    this.getInfraestruturasActivas();
    this.cargarOpciones();
  }

  getAllTipoMemorandumsGrupoTrue() {
    this.tipoMemorandumService.getTipoMemorandumGrupoTrue(this.tipo)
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
        this.getMemorandumsDesignacion(this.filePersonal.idFilePersonal);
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

      if (this.condicionLaboral !== null) {
        if (this.condicionLaboral.tipo == 'CONTRATO') {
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
    this.getMemorandumsDesignacion(this.filePersonal.idFilePersonal);
  }

  getMemorandumsDesignacion(idFilePersonal: number) {
    this.memorandumService.getAllMemorandumsDesignacion(
      this.pagina,
      idFilePersonal,
      this.buscar === '' ? '*' : this.buscar,
    )
      .pipe(
        tap(response => {
          (response.content as MemorandumDesigancion[]).forEach(memorandumDesignacion => {
          });
        })
      ).subscribe(response => {
      this.memorandumsDesignacion = response.content as MemorandumDesigancion[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber + 1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  amMemorandumDesignacion(memorandumDesignacion: MemorandumDesigancion, amMemorandumDesignacion) {
    if (this.condicionLaboral !== null) {
      if (memorandumDesignacion !== undefined) {
        this.editarMemorandum = true;
        this.memorandumDesignacion = memorandumDesignacion;
        
        this.ngModal.open(amMemorandumDesignacion, this.modalOptions);
        this.titulo = `Editar Memorandum - ${memorandumDesignacion.tipoMemorandum.descripcion}`;
        this.memorandum = new Memorandum();
      } else {
        this.memorandumService.getAllMemorandumActivo(this.empleado.idpersona)
        .subscribe((response) => {
          if(response) {
            swal.fire('Alerta', `<b>Tienes un memorandum activo, no puedes hacer un nuevo registro</b>`, 'warning');
          } else {
            this.editarMemorandum = false;
            this.memorandumDesignacion = new MemorandumDesigancion();
            this.ngModal.open(amMemorandumDesignacion, this.modalOptions);
            this.titulo = `Nuevo Memorandum`;
            this.memorandum = new Memorandum();
          }
        })
      }
    } else {
      swal.fire('Alerta', `<b>No puede realizar un registro, por que no tiene un Item o contrato VIGENTE</b>`, 'warning');
    }
  }

  getAllDepartamentosActivos(id) {
    this.departamentoService.getAllDepartamentosInfraestructura(id)
      .subscribe((response) => {
        this.departamentos = response;
        this.departamento = response[0];
        this.getMunicipiosDisponiblesForAsignacion();
      });
  }

  getAllProvinciasByDepartamentoActivos() {
    this.provincias = [];
    this.municipios = [];
    this.provinciaService.getAllProvinciasActivos(this.departamento)
      .subscribe((response) => {
        this.provincias = response;
        this.provincia = response[0];
        this.getMunicipiosDisponiblesForAsignacion();
      });
  }

  getMunicipiosDisponiblesForAsignacion() {
    this.municipios = [];
    this.municipio = new Municipio();
    this.municipioService.getAllMunicipiosLibres(this.memorandumDesignacion, this.departamento)
      .subscribe((response) => {
        this.municipios = response;
        this.municipio = response[0];
      });
  }

  getInfraestruturasActivas() {
    this.infraestructuraService.getAllInfraestructura()
      .subscribe((response) => {
        this.infraestructuras = response;
        this.total = response.length;
      });
  }

  cambioPagina(event) {
    this.pagina = event - 1;
    // this.getMemorandums();
  };

  compararInfraestructura(o1: Infraestructura, o2: Infraestructura): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idInfraestructura === o2.idInfraestructura;
  }

  compararTipoMemorandum(o1: TipoMemorandum, o2: TipoMemorandum): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idTipoMemorandum === o2.idTipoMemorandum;
  }

  createMemorandumDesignacion(memorandumDesignacion: MemorandumDesigancion): void {
    this.memorandumDesignacion.tipoMemorandum = memorandumDesignacion.tipoMemorandum;
    this.memorandumDesignacion.condicionLaboral = this.condicionLaboral;
    this.memorandumDesignacion.empleado = this.empleado;

    this.memorandumService.createMemorandumDesignacion(this.memorandumDesignacion)
      .subscribe((response) => {
        if(memorandumDesignacion.tipoMemorandum.asignacionMunicipio=='AUTOMATICO') {
          this.unidadOrganizacionalService.getUnidadOrganizacional(memorandumDesignacion.infraestructura.idInfraestructura)
          .subscribe((responseData) => {
            this.unidadOrganizacional = responseData;

            this.asignacionMunicipio = new AsignacionMunicipio();
            this.asignacionMunicipio.memorandumDesignacion = response.memorandumDesignacion;
            this.asignacionMunicipio.activo = true;

            this.asignacionMunicipio.municipio = responseData.municipio;

            this.memorandumService.createAsignacionMunicipio(this.asignacionMunicipio)
              .subscribe((response) => {
                console.log(`${response.mensaje}`)
              });
            this.getCondicionLaboral();
          });
        }
        this.ngModal.dismissAll();
        this.getTipoListaMemorandums();
        this.getAllMemorandums(this.filePersonal.idFilePersonal);
        swal.fire('Nuevo Registro', `<b>${response.memorandumDesignacion.nroMemorandum}</b> : ${response.mensaje}`, 'success');
      });
  }

  updateMemorandumDesignacion(memorandumDesignacion: MemorandumDesigancion): void {
    console.log('entra a editar... ');

    this.memorandumDesignacion.tipoMemorandum = memorandumDesignacion.tipoMemorandum;
    this.memorandumDesignacion.condicionLaboral = this.condicionLaboral;
    this.memorandumDesignacion.empleado = this.empleado;

    this.memorandumService.updateMemorandumDesignacion(this.memorandumDesignacion)
      .subscribe((response) => {
        this.ngModal.dismissAll();
        this.getTipoListaMemorandums();
        swal.fire('Registro editado', `<b>${response.memorandumDesignacion.nroMemorandum}</b> : ${response.mensaje}`, 'success');
      });
  }

  designacionMunicipio(memorandumDesignacion, asignar) {
    if (this.condicionLaboral !== null) {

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
        this.getCondicionLaboral();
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
    this.departamento = new Departamento();
    this.provincia = new Provincia();
    this.municipio = new Municipio();
    this.ngModal.dismissAll();
  }

  reporte(memorandumDesignacion, reporteAsignar) {
    this.ngModal.open(reporteAsignar, this.modalOptionsReporteAsignar);
    this.titulo = 'Reporte de Asignación de Municipios';

    this.cargando = true;
    this.memorandumService.getReporteAsignacion(memorandumDesignacion.idMemorandum).pipe(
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

  cerrarMemo() {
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
  modalUpload(memorandumDesignacion: any, subirArchivo) {
    this.ngModal.open(subirArchivo, this.modalUploadOptions);
    this.idMemorandum = memorandumDesignacion.idMemorandum;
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
      const {name, size, type} = event.target.files[0];
      const [file] = event.target.files;
      reader.readAsDataURL(file);
      reader.onload = () => {
        this.archivos.push({
          nombre: name,
          tamanio: getTamanioArchivo(size) + ' ' + getArchivoTamanioUnidad(size),
          tipo: type,
          progreso: 0,
          img: this.smsArchivoNoValido.length > 0 ? '' : reader.result as string,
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

  cargarOpciones() {
    // if (this.tipo === 'administrativo') {
    //   this.opciones = [
    //     {nombre: 'OTROS MEMORANDUMS', ruta: this.rutaMemorandum, activo: true},
    //     {nombre: 'GESTOR ARCHIVOS', ruta: this.rutaArchivosMemorandum, activo: false}
    //   ];
    // } else {
    //   this.opciones = [
    //     {nombre: 'MEMORANDUMS ASIGNACION', ruta: this.rutaMemorandum, activo: true},
    //     {nombre: 'OTROS MEMORANDUMS', ruta: this.rutaMemorandumOtros, activo: false},
    //     {nombre: 'GESTOR ARCHIVOS', ruta: this.rutaArchivosMemorandum, activo: false}
    //   ];
    // }

    this.opciones = [
      {nombre: 'MEMORANDUMS ASIGNACION', ruta: this.rutaMemorandum, activo: true},
      {nombre: 'OTROS MEMORANDUMS', ruta: this.rutaMemorandumOtros, activo: false},
      {nombre: 'GESTOR ARCHIVOS', ruta: this.rutaArchivosMemorandum, activo: false}
    ];
  }

  finalizarMemorandu(memorandum, mFinalizar) {
    if( memorandum.cerrado ) {
      this.ngModal.open(mFinalizar, this.modalOptionsAsignar);
      this.memorandum = memorandum;
    } else {
      swal.fire(
        'Alerta',
        `<b>No es posible finalizar, por que el memorandum aun se encuentra ABIERTO</b>`,
        'warning'
      );
    }
  }

  finalizarMemorandumComisionAdministrativo(memorandum, mFinComisionAdm) {
    if( memorandum.cerrado ) {
      this.getAllUnidadOrganizacional();
      this.ngModal.open(mFinComisionAdm, this.modalOptionsAsignar);
      this.memorandum = memorandum;
    } else {
      swal.fire(
        'Alerta',
        `<b>No es posible finalizar, por que el memorandum aun se encuentra ABIERTO</b>`,
        'warning'
      );
    }
  }

  bajaMemorandum(memorandum) {
    swal.fire({
      title: 'Estás seguro?',
      text: `Dar de baja el memorandúm: ${memorandum.nroMemorandum}?.`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Baja!'
    })
    .then((result) => {
      if (result.value) {
        this.memorandumService.updateBajaMemorandumDesignacion(memorandum)
        .subscribe((response) => {

          if(memorandum.tipoMemorandum.asignacionMunicipio == 'AUTOMATICO' || memorandum.tipoMemorandum.verFechaFin == true) {
            // Recupera los municipios activos segun el memorandumDesignación
            this.memorandumService.getMunicipiosActivosMemorandum(memorandum)
            .subscribe((responseMunicipiosActivos) => {
              this.asignacionMunicipioActivos = responseMunicipiosActivos;
              // Actulaliza a estado false en la tabla ItemMunicipio segun memorandum y municipio
              this.asignacionMunicipioActivos.forEach((asignacionMunicipio, index, arr) => {
                this.itemMunicipioServicie.updateItemMunicipioBaja(memorandum.idMemorandum, asignacionMunicipio.municipio.idMunicipio)
                .subscribe((responseUpdate) => {
                  console.log(responseUpdate.mensaje);

                  swal.fire('La baja fue exitosa!', `${response.mensaje}`, 'success');
                  this.getMemorandumsDesignacion(this.filePersonal.idFilePersonal);
                  this.close();
                }); 
              });
            });
          } else {
            swal.fire('La baja fue exitosa!', `${response.mensaje}`, 'success');
            this.getMemorandumsDesignacion(this.filePersonal.idFilePersonal);
            this.close();
          }
        });
      }
    });
  }

  bajaMemorandumComision(memorandum) {
    swal.fire({
      title: 'Estás seguro?',
      text: `Dar de baja el memorandúm: ${memorandum.nroMemorandum}?.`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Baja!'
    })
    .then((result) => {
      if (result.value) {
        this.memorandumService.updateBajaMemorandumDesignacion(memorandum)
          .subscribe((response) => {
            this.orgranigramaDetalle = this.condicionLaboral.organigramaDetalle;
            this.orgranigramaDetalle.unidadorganizacional = this.unidadOrganizacionalSeleccionado;

            this.organigramaDetaleService.updateOrganigramaDetalle(this.orgranigramaDetalle)
            .subscribe((responseOrganigramaDetalle) => {
              console.log(responseOrganigramaDetalle.mensaje);
              // Recupera los municipios activos segun el memorandumDesignación
              this.memorandumService.getMunicipiosActivosMemorandum(memorandum)
              .subscribe((responseMunicipiosActivos) => {
                this.asignacionMunicipioActivos = responseMunicipiosActivos;
                // Actulaliza a estado false en la tabla ItemMunicipio segun memorandum y municipio
                this.asignacionMunicipioActivos.forEach((asignacionMunicipio, index, arr) => {
                  this.itemMunicipioServicie.updateItemMunicipioBaja(memorandum.idMemorandum, asignacionMunicipio.municipio.idMunicipio)
                  .subscribe((responseUpdate) => {
                    console.log(responseUpdate.mensaje);

                    swal.fire('La baja fue exitosa!', `${response.mensaje}`, 'success');
                    this.getMemorandumsDesignacion(this.filePersonal.idFilePersonal);
                    this.getCondicionLaboral();
                    this.close();
                  }); 
                });
              });
            });
            this.close();
          });
      }
    });
  }

  verFecha(tipoMemorandum) {
    if(tipoMemorandum==null) {
      this.verCampoFechaFin = false;
    } else if (tipoMemorandum.verFechaFin) {
      this.verCampoFechaFin = true;
    } else {
      this.verCampoFechaFin = false;
    }
  }

  habilitarUltimoMemorandum(memorandum) {
    swal.fire({
      title: 'Estás seguro?',
      text: `Habilitar ultimo memorandum?.`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, habilitar!'
    })
      .then((result) => {
        if (result.value) {
          this.memorandumService.updateHabilitarMemorandum(memorandum.empleado.idpersona)
          .subscribe((response) => {
            if( response.status == 200) {
              swal.fire('Alerta!', `${response.mensaje}`, 'warning');
            } else if (response.status == 201) {
              
              // Recupera los municipios activos segun el memorandumDesignación
              this.memorandumService.getMunicipiosActivosMemorandum(response.memorandum)
              .subscribe((responseMunicipiosActivos) => {
                this.asignacionMunicipioActivos = responseMunicipiosActivos;

                // Actulaliza a estado true en la tabla ItemMunicipio segun memorandum y municipio
                this.asignacionMunicipioActivos.forEach((asignacionMunicipio, index, arr) => {
                  this.itemMunicipioServicie.updateItemMunicipioAlta(
                    asignacionMunicipio.memorandumDesignacion.idMemorandum, 
                    asignacionMunicipio.municipio.idMunicipio
                  )
                  .subscribe((responseUpdate) => {
                    console.log(responseUpdate.mensaje);

                    this.orgranigramaDetalle = this.condicionLaboral.organigramaDetalle;
                    // Obtiene la unidad organizacional anterior del memorandum para volverlo a asignar
                    this.unidadOrganizacionalService.getDataUnidadOrganizacional(response.memorandum.idMemorandum)
                    .subscribe((responseUnidadOrganizacional) => {
                      this.orgranigramaDetalle.unidadorganizacional = responseUnidadOrganizacional;
                      // Actualiza el registro volviendo su lugar de trabajo inicial
                      this.organigramaDetaleService.updateOrganigramaDetalle(this.orgranigramaDetalle)
                      .subscribe((responseUpdateOrganigrama) => {
                        console.log(responseUpdateOrganigrama.mensaje);
                        this.getMemorandumsDesignacion(this.filePersonal.idFilePersonal);
                        this.getCondicionLaboral();
                        swal.fire('Se habilito correctamente!', `${response.mensaje}`, 'success');
                        this.close();
                      });
                    });
                  }); 
                });
              });
            } else {
              swal.fire('Error al Editar', response.mensaje, 'error');
            }
          });
        }
      });
  }

  getAllUnidadOrganizacional() {
    this.unidadOrganizacionalService.getAllUnidadOrganizacional()
    .subscribe((response) => {
      this.unidadesOrganizacionales = response;
    });
  }

  modalUploadPDF(memorandumDesignacion, subirArchivoPDF){
    this.idMemorandum = memorandumDesignacion.idMemorandum;
    console.log(memorandumDesignacion.nombreArchivo);
    this.archivo = null;
    this.getCargarPDFRespaldo(this.idMemorandum);
    this.ngModal.open(subirArchivoPDF, this.modalUploadOptions);
  }

  seleccionarArchivoPDF(event){
    this.archivo = event.target.files[0];    
    if(this.archivo.type!=='application/pdf'){
      this.archivo = null;
      swal.fire(
        'Atención',
        `El documento no es PDF`,
        'error'
      ).then(() => this.ngModal.dismissAll());
    }
  }

  cargarArchivoPDF(){

    this.memorandumService.subirRespaldoPDF(this.archivo, this.idMemorandum).subscribe((response) => {
      swal.fire(
        'Correcto',
        `Se subio el documento correctamente`,
        'success'
      ).then(() => this.ngModal.dismissAll());
    });
  }

  b64toBlob (b64Data, contentType='', sliceSize=512) {
    const byteCharacters = atob(b64Data);
    const byteArrays = [];

    for (let offset = 0; offset < byteCharacters.length; offset += sliceSize) {
      const slice = byteCharacters.slice(offset, offset + sliceSize);

      const byteNumbers = new Array(slice.length);
      for (let i = 0; i < slice.length; i++) {
        byteNumbers[i] = slice.charCodeAt(i);
      }

      const byteArray = new Uint8Array(byteNumbers);
      byteArrays.push(byteArray);
    }

    const blob = new Blob(byteArrays, {type: contentType});
    return blob;
  }

  visualizarPDFRespaldo() {
    const reporte = document.createElement('embed');
    reporte.setAttribute('style', 'display:block;');
    reporte.src = this.reporteUrl;
    reporte.type = 'application/pdf';
    reporte.width = '100%';
    reporte.height = '600px';
    document.getElementById('pdfvizualizadorRespaldo').appendChild(reporte);
  }

  getCargarPDFRespaldo(idMemorandum) {

    // const removetag = document.getElementById('pdfvizualizadorRespaldo');
    // while (removetag.firstChild) {
    //   removetag.removeChild(removetag.firstChild);
    // }

    this.memorandumService.obtenerPdf(idMemorandum).subscribe((response)=>{ 
      let data = response.pdf;
      let fileblob = this.b64toBlob(data, 'application/pdf');
      this.reporteUrl = window.URL.createObjectURL(fileblob);      
      this.visualizarPDFRespaldo(); 
    });     
  }

}
