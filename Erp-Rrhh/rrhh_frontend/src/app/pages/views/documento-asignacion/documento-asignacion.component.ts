import { THIS_EXPR } from '@angular/compiler/src/output/output_ast';
import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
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

@Component({
  selector: 'app-documento-asignacion',
  templateUrl: './documento-asignacion.component.html',
  styleUrls: ['./documento-asignacion.component.css']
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
  tituloPanel: String = 'Asignación de centros de salud a medicos';
  titulomodal: String;
  total: number = 0;
  verDetalleAsignacion: Boolean = true;
  verFormularioRegistro: Boolean = false;
  verCentrosAsignados: Boolean = false;
  modalOptions: NgbModalOptions;

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;  

  buscar:string;
  estado:string;
  pageSize:number;
  /****************************/

  constructor(
    private ngModal: NgbModal,
    private empleadoService: EmpleadoService,
    private documentoAsignacionService: DocumentoAsignacionService,
    private memorandumService: MemorandumService,
    private condicionLaboralService: CondicionlaboralService,
    private municipioService: MunicipioService,
    private centroSaludService: CentroSaludService,
    private asignacionCentroSaludService: AsignacionCentroSaludService
  ) { 
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl'
    };
  }

  ngOnInit() {

    this.buscar = '';
    this.getEmpleadoMedicoByDescripcion();
    this.rutaImagen = `${environment.host}/api/uploads/img/`;
  }

  getEmpleadoMedicoByDescripcion() {

    this.medicos = [];

    this.empleadoService.getEmpleadoMedicoByDescripcion(this.buscar == '' ? '*' : this.buscar, this.pagina)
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
    this.titulomodal = `Asignación de centros de salud al medico: ${this.medico.nombres + this.medico.primerApellido + ' ' + (this.medico.segundoApellido!=''?this.medico.segundoApellido:'')}`;
    this.ngModal.open(modalAsignacion, this.modalOptions);
    this.getBuscarDocumentacionAsignacion();
    this.getMemorandumDesignacionActivo();
    this.getEmpleado(medico);
    this.getMunicipiosAsignados();
  }

  getBuscarDocumentacionAsignacion() {
    this.documentoAsignacionService
    .getAllDocumentoAsignacionByNroDocumentoAsignacion(
      this.pagina,
      this.medico,
      this.buscar == '' ? '*' : this.buscar
      )
    .pipe(
      tap((response) => {
        (response.content as DocumentoAsignacion[]).forEach((documentoAsignacion) => {});
      })
    )
    .subscribe((response) => {
      this.documentosAsignaciones = response.content as DocumentoAsignacion[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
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
      console.log('DocumentoAsignacion:', this.documentoAsignacion);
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
      this.verDetalleAsignacion = true;
      this.verFormularioRegistro = false;
      this.getBuscarDocumentacionAsignacion();
      swal.fire('Nuevo Registro', `<b>${response.documentoAsignacion.nroDocumentoAsignacion}</b> : ${response.mensaje}`, 'success');
    });
  }

  getMunicipiosAsignados() {
    this.municipioService.getAllMunicipiosAsignados(this.medico)
    .subscribe((response) => {
      this.municipios = response;
    });
  }

  getCentroSaludDisponibles() {
    this.centrosSaludDisponibles = [];
    this.centroSalud = null;
    console.log('DocumentoAsigancion:', this.documentoAsignacion);
    this.centroSaludService.getCentrosSaludDisponibles(this.municipio, this.documentoAsignacion)
    .subscribe((response) => {
      this.centrosSaludDisponibles = response;
    });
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
      text: '¡Desasignar Centros de Salud!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Desasignar!'
    })
    .then((result) => {
      if (result.value) {
        this.asignacionCentroSalud.activo = false;
        this.asignacionCentroSaludService.updateAsignacionCentroSalud(asignacionCentroSalud)
        .subscribe((response) => {
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
          this.getAsignacionCentroSalud();
        });
      }
    });
  }

  asignarCentroSalud(asignacionCentroSalud) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Asignar Centro de Salud!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Desasignar!'
    })
    .then((result) => {
      if (result.value) {
        this.asignacionCentroSalud.activo = true;
        this.asignacionCentroSaludService.updateAsignacionCentroSalud(asignacionCentroSalud)
        .subscribe((response) => {
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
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
<<<<<<< HEAD:Erp-Rrhh/rrhh_frontend/src/app/pages/views/asignacion-centro-salud/asignacion-centro-salud.component.ts
          this.getBuscarAsignacionCentroSalud();
          this.getMemorandumAsignacionActiva();
=======
          this.getBuscarDocumentacionAsignacion();
>>>>>>> 536c20cfa350508b6b17b752bc4728370ac889e5:Erp-Rrhh/rrhh_frontend/src/app/pages/views/documento-asignacion/documento-asignacion.component.ts
        });
      }
    });
  }

  darAltaDocumentoAsignacion(documentoAsignacion) {
    swal.fire({
      title: 'Estás seguro?',
<<<<<<< HEAD:Erp-Rrhh/rrhh_frontend/src/app/pages/views/asignacion-centro-salud/asignacion-centro-salud.component.ts
      text: '¡Dar de alta la asignación!',
=======
      text: '¡Dar de alta la Documentación Asignacion!',
>>>>>>> 536c20cfa350508b6b17b752bc4728370ac889e5:Erp-Rrhh/rrhh_frontend/src/app/pages/views/documento-asignacion/documento-asignacion.component.ts
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Desasignar!'
    })
    .then((result) => {
      if (result.value) {
        documentoAsignacion.activo = true;
        this.documentoAsignacionService.updateDocumentacionAsignacion(documentoAsignacion)
        .subscribe((response) => {
          swal.fire('Dar de Alta!', `${response.mensaje}`, 'success');
<<<<<<< HEAD:Erp-Rrhh/rrhh_frontend/src/app/pages/views/asignacion-centro-salud/asignacion-centro-salud.component.ts
          this.getBuscarAsignacionCentroSalud();
          this.getMemorandumAsignacionActiva();
=======
          // this.getBuscarDocumentacionAsignacion();
          // this.getMemorandumAsignacionActiva();
>>>>>>> 536c20cfa350508b6b17b752bc4728370ac889e5:Erp-Rrhh/rrhh_frontend/src/app/pages/views/documento-asignacion/documento-asignacion.component.ts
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
    this.ngModal.dismissAll();
  }

  volver() {
    this.verDetalleAsignacion = true;
    this.verFormularioRegistro = false;
    this.verCentrosAsignados = false;
  }

  cancelar() {
    this.verDetalleAsignacion = true;
    this.verFormularioRegistro = false;
  }
}
