import { THIS_EXPR } from '@angular/compiler/src/output/output_ast';
import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { catchError, tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { DocumentoAsignacion } from '../../../entities/DocumentoAsignacion';
import { CentroSalud } from '../../../entities/centro-salud';
import { CondicionLaboral } from '../../../entities/condicionlaboral';
import { Empleado } from '../../../entities/empleado';
import { FilePersonal } from '../../../entities/filepersonal';
import { Medico } from '../../../entities/Medico';
import { MemorandumDesigancion } from '../../../entities/MemorandumDesigancion';
import { Municipio } from '../../../entities/Municipio';
import { AsignacionCentroSalud } from '../../../entities/AsignacionCentroSalud';
import { CentroSaludService } from '../centro-salud/centro-salud.service';
import { CondicionlaboralService } from '../condicionlaboral/condicionlaboral.service';
import { EmpleadoService } from '../empleado/empleado.service';
import { MemorandumService } from '../memorandum/memorandum.service';
import { MunicipioService } from '../municipio/municipio.service';
import { AsignacionCentroSaludService } from '../asignacion-centro-salud/asignacion-centro-salud.service';
import { DocumentoAsignacionService } from './documento-asignacion.service';
import { ReportesService } from '../reportes/reportes.service';
import { throwError } from 'rxjs';
import { InfraestructuraService } from '../infraestructura/infraestructura.service';
import { ReportePersonalService } from '../reportes-personal/reporte-personal.service';

@Component({
  selector: 'app-documento-asignacion',
  templateUrl: './documento-asignacion.component.html',
  styles: [`nz-select {
    width: 100%;
  }`]
})
export class DocumentoAsignacionComponent implements OnInit {

  medicos: Medico[];
  medico: Medico;
  empleado: Empleado;
  filePersonal: FilePersonal;
  centroSaludAsignados: AsignacionCentroSalud[];
  memorandumDesignacion: MemorandumDesigancion;
  condicionLaboral: CondicionLaboral;
  documentoAsignacion: DocumentoAsignacion = new DocumentoAsignacion();
  documentosAsignaciones: DocumentoAsignacion[];
  documentoAsignacionActiva: AsignacionCentroSalud;
  municipios: Municipio[];
  centrosSaludDisponibles: CentroSalud[];
  municipio: Municipio;
  centroSalud: CentroSalud;
  asignacionesCentrosSalud: AsignacionCentroSalud[];
  asignacionCentroSalud: AsignacionCentroSalud = new AsignacionCentroSalud();

  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;
  tituloPanel: String = 'Asignación de centros de salud a médicos';
  titulomodal: String;
  total: number = 0;
  verDetalleAsignacion: Boolean = true;
  verFormularioRegistro: Boolean = false;
  verCentrosAsignados: Boolean = false;
  modalOptions: NgbModalOptions;
  modalOptionsPdf: NgbModalOptions;
  modalOptionsReporte: NgbModalOptions;
  cargandoReporte: Boolean = false;
  reporteUrl: string;

  /*******Para paginador documento asginacion*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;

  buscar:string;
  estado:string;
  pageSize:number;
  /****************************/

  /*******Para paginador asignacion*******/
  itemsPageAsignacion:number;
  currenPageAsignacion:number;
  totalElementsAsignacion:number;
  totalPagesAsignacion:number;
  paginaAsignacion:number=0;

  buscarAsignacion:string = '';
  estadoAsignacion:string;
  pageSizeAsignacion:number;
  /****************************/
  infraestructuras: any;
  unidades: any;
  iduo: number;
  cargando: boolean;
  nombreReporte: string;

  habilitarBoton: boolean;
  habilitarComboCentrosDeSalud: boolean;

  editar: boolean[];

  constructor(
    private ngModal: NgbModal,
    private empleadoService: EmpleadoService,
    private documentoAsignacionService: DocumentoAsignacionService,
    private memorandumService: MemorandumService,
    private condicionLaboralService: CondicionlaboralService,
    private municipioService: MunicipioService,
    private centroSaludService: CentroSaludService,
    private asignacionCentroSaludService: AsignacionCentroSaludService,
    private reporteService: ReportesService,
    private reporteServicePersonal: ReportePersonalService,
    private infraestructuraService: InfraestructuraService
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl'
    };
    this.modalOptionsPdf = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: 'xl'
    };
    this.modalOptionsReporte = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.buscar = '';
    this.rutaImagen = `${environment.host}/api/uploads/img/`;
    this.getAllInfraestructura();
    this.getUnidadesOrganizacionales();
    this.habilitarComboCentrosDeSalud = false;
    this.editar = [false];
  }

  buscarEmpleado() {

    this.medicos = [];
    this.empleadoService.getEmpleadoMedicoByDescripcion(this.buscar == '' ? '*' : this.buscar, this.pagina, 'A')
    .subscribe((response) => {
      this.medicos = response.content;

      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  asignacionCentroSaludMedico(medico, modalAsignacion) {
    this.medico = medico;
    this.titulomodal = `Asignación de centros de salud al médico: ${this.medico.nombres +' '+ this.medico.primerApellido + ' ' + (this.medico.segundoApellido!=''?this.medico.segundoApellido:'')}`;
    this.ngModal.open(modalAsignacion, this.modalOptions);

    this.getEmpleado(medico);
    this.getBuscarDocumentacionAsignacion();
    this.getMemorandumDesignacionActivo();
    this.getMunicipiosAsignados();
  }

  getBuscarDocumentacionAsignacion() {
    this.documentoAsignacionService
    .getAllDocumentoAsignacionByNroDocumentoAsignacion(
      this.paginaAsignacion,
      this.medico,
      this.buscarAsignacion == '' ? '*' : this.buscarAsignacion
      )
    .pipe(
      tap((response) => {
        (response.content as DocumentoAsignacion[]).forEach((documentoAsignacion) => {});
      })
    )
    .subscribe((response) => {
      this.documentosAsignaciones = response.content as DocumentoAsignacion[];
      this.habilitarBoton = this.documentosAsignaciones.some(valor => valor.activo === true);
      this.total = response.totalElements;

      this.itemsPageAsignacion = response.pageable.pageSize;
      this.currenPageAsignacion = response.pageable.pageNumber+1;
      this.totalElementsAsignacion = response.totalElements;
      this.totalPagesAsignacion = response.totalPages;
    });
  }

  getMemorandumDesignacionActivo() {
    this.memorandumService.getMemorandumDesignacionActivo(this.medico)
    .subscribe((response) => {
      this.memorandumDesignacion = response;
    })
  }

  getEmpleado(medico) {
    this.empleadoService.getEmpleado(medico.idpersona).subscribe((response) => {
      this.empleado = response;
      this.condicionLaboralService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
        this.getCondicionLaboral();
        this.getMedico();
      });
    });
  }

  getMedico() {
    this.empleadoService.getMedico(this.empleado.idpersona).subscribe((response) => {
      this.medico = response;
    });
  }

  getCondicionLaboral() {
    this.condicionLaboralService.getCondicionLaboral(this.filePersonal).subscribe((condicionlaboral) => {
      this.condicionLaboral = condicionlaboral;
    });
  }

  nuevaAsignacion(){
    if ( this.condicionLaboral !== null ) {
      this.documentoAsignacion = new DocumentoAsignacion();
      this.verDetalleAsignacion = false;
      this.verFormularioRegistro = true;
    } else {
      swal.fire('Alerta!', `<b>No tiene un contrato o item vigente asignado.</b>`, 'warning');
    }
  }

  create(): void {
    this.documentoAsignacion.medico = this.medico;
    this.documentoAsignacionService.createDocumentoAsignacion(this.documentoAsignacion)
    .subscribe((response) => {
      if(response.status == 200) {
        this.verDetalleAsignacion = true;
        this.verFormularioRegistro = false;
        this.getBuscarDocumentacionAsignacion();
        swal.fire(
          "Nuevo Registro",
          `<b>${response.documentoAsignacion.nroDocumentoAsignacion}</b> : ${response.mensaje}`,
          "success"
        );
      } else if (response.status == 204) {
        swal.fire(
          "Alerta",
          `<b>${response.mensaje}</b>`,
          "warning"
        );
      } else {
        swal.fire(
          "Alerta",
          `<b>${response.mensaje}</b>`,
          "error"
        );
      }
    });
  }

  getMunicipiosAsignados() {
    this.municipioService.getAllMunicipiosAsignados(this.medico)
    .subscribe((response) => {
      this.municipios = response;
      this.asignacionCentroSalud.centroSalud = null;
      if( this.municipios.length > 0 ) {
        this.municipio = this.municipios[0];
      } else {
        this.municipio = null;
      }
    });
  }

  getCentroSaludDisponibles() {
    this.centrosSaludDisponibles = [];
    this.centroSalud = null;
    if ( this.municipio ){
      this.centroSaludService.getCentrosSaludDisponibles(this.municipio, this.documentoAsignacion.medico.idpersona)
      .subscribe((response) => {
        this.centrosSaludDisponibles = response;
        this.habilitarComboCentrosDeSalud = response.length > 0;
      });
    }
  }

  getAsignacionCentroSalud() {
    this.asignacionCentroSaludService.getAllCentrosSaludAsignados(this.documentoAsignacion)
    .subscribe((response) => {
      this.asignacionesCentrosSalud = response;
    });
  }

  detalleDocumentoAsignacion(documentoAsignacion) {
    this.documentoAsignacion = documentoAsignacion;
    this.verDetalleAsignacion = false;
    this.verCentrosAsignados = true;

    this.getAsignacionCentroSalud();
    this.getCentroSaludDisponibles();
  }

  createTrabajoCentroSalud(): void {
    this.asignacionCentroSalud.documentoAsignacion = this.documentoAsignacion;
    this.asignacionCentroSaludService.createAsignacionCentroSalud(this.asignacionCentroSalud)
    .subscribe((response) => {
      this.getCentroSaludDisponibles();
      this.getAsignacionCentroSalud();
      swal.fire('Nueva Asignación', `<b>${response.asignacionCentroSalud.centroSalud.nombreCentroSalud}</b> : ${response.mensaje}`, 'success');
    });
  }

  desasignarCentroSalud(asignacionCentroSalud) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Eliminar Asignación!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, eliminar!'
    })
    .then((result) => {
      if (result.value) {
        asignacionCentroSalud.activo = false;
        this.asignacionCentroSaludService.updateAsignacionCentroSalud(asignacionCentroSalud)
        .subscribe((response) => {
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
          this.getCentroSaludDisponibles();
          this.getAsignacionCentroSalud();
        });
      }
    });
  }

  darBajaDocumentoAsignacion(documentoAsignacion) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Dar de baja la asignación!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Desasignar!'
    })
    .then((result) => {
      if (result.value) {
        documentoAsignacion.activo = false;
        this.documentoAsignacionService.updateDocumentacionAsignacion(documentoAsignacion)
        .subscribe((response) => {
          swal.fire('Dado de baja!', `${response.mensaje}`, 'success');
          this.getBuscarDocumentacionAsignacion();
        });
      }
    });
  }

  darAltaDocumentoAsignacion(documentoAsignacion) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Dar de alta la Documentación Asignacion!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Desasignar!'
    })
    .then((result) => {
      if (result.value) {
        documentoAsignacion.activo = true;
        this.documentoAsignacionService.altaDocumentacionAsignacion(documentoAsignacion)
        .subscribe((response) => {
          if(response.status == 1) {
            swal.fire('Alta!', `${response.mensaje}`, 'success');
            this.getBuscarDocumentacionAsignacion();
          } else {
            swal.fire('Alerta!', `${response.mensaje}`, 'warning');
            this.getBuscarDocumentacionAsignacion();
          }
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  closeAsignacion(): void {
    this.verDetalleAsignacion = true;
    this.verFormularioRegistro = false;
    this.verCentrosAsignados = false;
    this.habilitarComboCentrosDeSalud = false;
    this.ngModal.dismissAll();
  }

  volver() {
    this.verDetalleAsignacion = true;
    this.verFormularioRegistro = false;
    this.verCentrosAsignados = false;
    this.habilitarComboCentrosDeSalud = false;
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getEmpleadoMedico();

  };

  cambioPaginaAsignacion(event) {
    this.paginaAsignacion = event-1;
    this.getBuscarDocumentacionAsignacion();
  };

  cancelar() {
    this.verDetalleAsignacion = true;
    this.verFormularioRegistro = false;
  }

  getCargarReporte(mPdf, idPersona) {
    this.ngModal.open(mPdf, this.modalOptionsPdf);
    this.cargandoReporte = true;
    this.deletehijo(idPersona);
  }

  deletehijo(idPersona) {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteAsignacionEstablecimientoSalud(idPersona);
  }

  getReporteAsignacionEstablecimientoSalud(idPersona) {

    this.reporteService.getReporteAsignacionPdf(idPersona).pipe(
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

  visualizarReporte() {
    const reporte = document.createElement('embed');
    reporte.setAttribute('style', 'display:block;');
    reporte.src = this.reporteUrl;
    reporte.type = 'application/pdf';
    reporte.width = '100%';
    reporte.height = '600px';
    document.getElementById('pdfvizualizador').appendChild(reporte);
  }

  finalizarAsignacion(){
    swal.fire({
      title: 'Estás seguro?',
      text: 'Si continua, NO podrá asignar más centros de salud al memorandum actual',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Continuar!'
    })
    .then((result) => {
      if (result.value) {
        this.documentoAsignacionService.finalizarAsignacion(this.documentoAsignacion)
        .subscribe((response) => {
          swal.fire('Se finalizó la asignación de centros de salud', `${response.mensaje}`, 'success');
          this.closeAsignacion();
        });

      }
    });
  }

  getAllInfraestructura () {
    this.infraestructuraService.getAllInfraestructura().subscribe((data) => {
      this.infraestructuras = data;
    });
  }

  getUnidadesOrganizacionales () {
    this.reporteServicePersonal.getUnidadesOrganizacionales().subscribe((data) => {
      this.unidades = data;
      this.iduo = this.unidades[0].iduo;
      this.getEmpleadoMedico();
    });
  }

  getEmpleadoMedico(){
    if(this.iduo!=2){
      this.medicos = [];
      this.empleadoService.getEmpleadoMedicoInfraestructura(this.buscar == '' ? '*' : this.buscar, this.pagina, this.iduo)
      .subscribe((response) => {
        this.medicos = response.content;
        this.total = response.totalElements;
        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
    }else{
      this.buscarEmpleado();
    }
  }

  getCargarReporteMedico(tipoPersonal, reporteModal, tipo){
    if (tipo === 'pdf') {
      this.ngModal.open(reporteModal, this.modalOptionsReporte);
      this.deletehijoMedico(tipo, tipoPersonal);
    } else {
      this.getReportePersonal(tipo, tipoPersonal);
    }
  }

  getReportePersonal(tipo, tipoPersonal){
    this.cargando = true;
    this.empleadoService.getReporteMedicosCoordinacion(tipo, this.iduo).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/'+tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporteMedico(tipo);
    });
  }

  deletehijoMedico(tipo, tipoPersonal) {
    const removetag = document.getElementById('pdfvizualizadorMedico');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReportePersonal(tipo, tipoPersonal);
  }

  visualizarReporteMedico(tipo) {
    if (tipo === 'pdf') {

      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizadorMedico').appendChild(reporte);
    }

    if (tipo === 'xlsx') {
      const reporte = document.createElement('a');
      reporte.setAttribute('style', 'display:none;');
      document.body.appendChild(reporte);
      reporte.href = this.reporteUrl;
      reporte.download = this.nombreReporte + '.' + tipo;
      reporte.click();
    }
  }

  closeReporte(): void {
    this.ngModal.dismissAll();
  }

  // reporte excel crudo
  getCargarReporteMedicoExcel(tipo: string) {
    this.nombreReporte = 'reporteMedicosCoordinacionExcel';
    this.cargando = true;

    this.empleadoService.getReporteMedicosCoordinacionExcel(this.iduo).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/' + 'xlsx'});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporteMedico(tipo);
    });

  }
  updateDocumentoAsignacion(documentoAsignacion: DocumentoAsignacion, indice: number) {
    this.documentoAsignacionService.updateDocumentacionAsignacion(documentoAsignacion).subscribe((data: DocumentoAsignacion) => {
      console.log('se actualizo');
      this.editar[indice] = false;
    });
  }

}
