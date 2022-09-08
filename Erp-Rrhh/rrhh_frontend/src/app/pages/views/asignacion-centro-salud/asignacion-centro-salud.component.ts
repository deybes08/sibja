import { THIS_EXPR } from '@angular/compiler/src/output/output_ast';
import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { environment } from '../../../../environments/environment';
import { AsignacionCentroSalud } from '../../../entities/AsignacionCentroSalud';
import { CentroSalud } from '../../../entities/centro-salud';
import { CondicionLaboral } from '../../../entities/condicionlaboral';
import { Empleado } from '../../../entities/empleado';
import { FilePersonal } from '../../../entities/filepersonal';
import { Medico } from '../../../entities/Medico';
import { MemorandumDesigancion } from '../../../entities/MemorandumDesigancion';
import { Municipio } from '../../../entities/Municipio';
import { TrabajoCentroSalud } from '../../../entities/TrabajoCentroSalud';
import { CentroSaludService } from '../centro-salud/centro-salud.service';
import { CondicionlaboralService } from '../condicionlaboral/condicionlaboral.service';
import { EmpleadoService } from '../empleado/empleado.service';
import { MemorandumService } from '../memorandum/memorandum.service';
import { MunicipioService } from '../municipio/municipio.service';
import { TrabajoCentroSaludService } from '../trabajo-centro-salud/trabajo-centro-salud.service';
import { AsignacionCentroSaludService } from './asignacion-centro-salud.service';

@Component({
  selector: 'app-asignacion-centro-salud',
  templateUrl: './asignacion-centro-salud.component.html',
  styleUrls: ['./asignacion-centro-salud.component.css']
})
export class AsignacionCentroSaludComponent implements OnInit {

  medicos: Medico[];
  medico: Medico;
  empleado: Empleado;
  filePersonal: FilePersonal;
  centroSaludAsignados: AsignacionCentroSalud[];
  memorandumDesignacion: MemorandumDesigancion;
  condicionLaboral: CondicionLaboral;
  asignacionCentroSalud: AsignacionCentroSalud = new AsignacionCentroSalud;
  asignacionCentroSaludActiva: AsignacionCentroSalud;
  municipios: Municipio[];
  centrosSaludDisponibles: CentroSalud[];
  municipio: Municipio;
  centroSalud: CentroSalud;
  trabajoCentrosSalud: TrabajoCentroSalud[];
  trabajoCentroSalud: TrabajoCentroSalud = new TrabajoCentroSalud();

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
    private asignacionCentroSaludService: AsignacionCentroSaludService,
    private memorandumService: MemorandumService,
    private condicionLaboralService: CondicionlaboralService,
    private municipioService: MunicipioService,
    private centroSaludService: CentroSaludService,
    private trabajoCentroSaludService: TrabajoCentroSaludService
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
    this.getBuscarAsignacionCentroSalud();
    this.getMemorandumDesignacionActivo();
    this.getEmpleado(medico);
    this.getMemorandumAsignacionActiva();
    this.getMunicipiosAsignados();
  }

  getBuscarAsignacionCentroSalud() {
    this.asignacionCentroSaludService
    .getAllAsignacionCentroSaludByNroDocumentoAsignacion(
      this.pagina,
      this.medico,
      this.buscar == '' ? '*' : this.buscar
      )
    .pipe(
      tap((response) => {
        (response.content as AsignacionCentroSalud[]).forEach((asignacionCentroSalud) => {});
      })
    )
    .subscribe((response) => {
      this.centroSaludAsignados = response.content as AsignacionCentroSalud[];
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
      if( this.asignacionCentroSaludActiva !== null ) {
        swal.fire('Alerta!', `<b>Tiene una asignación vigente, para registrar uno nuevo no debe tener asignaciones vigentes.</b>`, 'warning');
      } else {
        this.verDetalleAsignacion = false;
        this.verFormularioRegistro = true;
      }
    } else {
      swal.fire('Alerta!', `<b>No tiene un contrato o item vigente asignado.</b>`, 'warning');
    }
  }

  getMemorandumAsignacionActiva() {
    this.asignacionCentroSaludService.getAsignacionCentroSaludActiva(this.medico).subscribe((asignacionCentroSalud) => {
      this.asignacionCentroSaludActiva = asignacionCentroSalud;
    });
  }

  create(): void {
    this.asignacionCentroSalud.medico = this.medico;
    this.asignacionCentroSaludService.createAsignacion(this.asignacionCentroSalud)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      swal.fire('Nuevo Registro', `<b>${response.asignacionCentroSalud.nroDocumentoAsignacion}</b> : ${response.mensaje}`, 'success');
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
    this.centroSaludService.getCentrosSaludDisponibles(this.municipio, this.asignacionCentroSalud)
    .subscribe((response) => {
      this.centrosSaludDisponibles = response;
    });
  }

  getTrabajoCentroSalud() {
    this.trabajoCentroSaludService.getAllCentrosSaludAsignados(this.asignacionCentroSalud)
    .subscribe((response) => {
      this.trabajoCentrosSalud = response;
    });
  }

  detalleAsignacionCentroSalud(detalleAsignacionCentroSalud) {
    this.asignacionCentroSalud = detalleAsignacionCentroSalud;
    this.verDetalleAsignacion = false;
    this.verCentrosAsignados = true;
    this.getTrabajoCentroSalud();
  }

  createTrabajoCentroSalud(): void {
    this.trabajoCentroSalud.asignacionCentroSalud = this.asignacionCentroSalud;
    this.trabajoCentroSaludService.createTrabajoCentroSalud(this.trabajoCentroSalud)
    .subscribe((response) => {
      this.getCentroSaludDisponibles();
      this.getTrabajoCentroSalud();
      swal.fire('Nueva Asignación', `<b>${response.trabajoCentroSalud.centroSalud.nombreCentroSalud}</b> : ${response.mensaje}`, 'success');
    });
  }

  desasignarCentroSalud(trabajoCentroSalud) {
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
        trabajoCentroSalud.activo = false;
        this.trabajoCentroSaludService.updateTrabajoCentroSalud(trabajoCentroSalud)
        .subscribe((response) => {
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
          this.getTrabajoCentroSalud();
        });
      }
    });
  }

  asignarCentroSalud(trabajoCentroSalud) {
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
        trabajoCentroSalud.activo = true;
        this.trabajoCentroSaludService.updateTrabajoCentroSalud(trabajoCentroSalud)
        .subscribe((response) => {
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
          this.getTrabajoCentroSalud();
        });
      }
    });
  }

  darBajaAsignacion(asignacionCentroSalud) {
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
        asignacionCentroSalud.activo = false;
        this.asignacionCentroSaludService.updateAsignacion(asignacionCentroSalud)
        .subscribe((response) => {
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
          this.getBuscarAsignacionCentroSalud();
          this.getMemorandumAsignacionActiva();
        });
      }
    });
  }

  darAtalAsignacion(asignacionCentroSalud) {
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
        asignacionCentroSalud.activo = true;
        this.asignacionCentroSaludService.updateAsignacion(asignacionCentroSalud)
        .subscribe((response) => {
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
          this.getBuscarAsignacionCentroSalud();
          this.getMemorandumAsignacionActiva();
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
