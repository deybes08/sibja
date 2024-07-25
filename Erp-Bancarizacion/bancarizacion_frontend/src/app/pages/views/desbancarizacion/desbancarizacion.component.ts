import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { DataDesbancarizacionDto } from '../../../DTO/DataDesbancarizacionDto';
import { DataDesbancarizadosDTO } from '../../../DTO/DataDesbancarizadosDTO';
import { MotivoDesbancarizacion } from '../../../entities/MotivoDesbancarizacion';
import { Departamento } from '../../../entities/departamento';
import { Seguimiento } from '../../../entities/seguimiento';
import { Persona } from '../../../entitiesSecondary/Persona';
import { MotivoDesbancarizacionService } from '../motivo-desbancarizacion/motivo-desbancarizacion.service';
import { DepartamentoService } from '../servicios/departamento.service';
import { DesbancarizacionService } from './desbancarizacion.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-desbancarizacion',
  templateUrl: './desbancarizacion.component.html',
  styleUrls: ['./desbancarizacion.component.css']
})
export class DesbancarizacionComponent implements OnInit {

  tituloPanel: String = 'DESBANCARIZACION';
  tituloModal: String = 'Desbancarizar';
  nroDocumento: String;

  persona: Persona = new Persona();
  cargando: boolean = true;
  mostrarMensaje: boolean = false;
  mostrarTabla: boolean = false;
  mensajeBusqueda: String;
  modalOptions: NgbModalOptions;
  data: DataDesbancarizacionDto = new DataDesbancarizacionDto();
  desbancarizados: DataDesbancarizadosDTO[];
  departamentos: Departamento[];
  motivos: MotivoDesbancarizacion[];

  seguimiento: Seguimiento = new Seguimiento();

  constructor(
    private desbancarizacionService: DesbancarizacionService,
    private ngModal: NgbModal, 
    private departamentoService: DepartamentoService,
    private motivoDesbancarizacionService: MotivoDesbancarizacionService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "sm",
    };
  }

  ngOnInit() {
    this.getAllDesbacarizadosToDay();
    this.getAllDepartamentos();
    this.getMotivosEstadoTrue();
  }

  getSearchPersonaBja() {
    this.mostrarTabla = false;
    this.cargando = false;
    this.mostrarMensaje = false;
    this.persona = new Persona();

    this.desbancarizacionService.getSearchPersonaBja(this.nroDocumento).subscribe((response) => {

      this.persona = response.persona;

      if(this.persona != null) {
        this.mostrarTabla = true;
      } else {
        this.mostrarTabla = false;
      }
      this.cargando = true;
    }, (e) => {
      this.cargando = true;
      this.mostrarMensaje = true;
      this.mensajeBusqueda = e;
    });
  }

  desbancarizar(): void {
    this.data.nroDocumento = this.persona.documentoIdentidad;
    this.data.tipo = this.persona.tipo;

    if(this.data.hojaDeRuta != null && this.data.departamento != null && this.data.motivo != null && this.data.fechaSolicitud != null) {

      this.desbancarizacionService.desbancarizar(this.data)
        .subscribe((response) => {
  
          this.ngModal.dismissAll();
          
          swal.fire('Exitoso!', response.mensaje, 'success');
          this.getAllDesbacarizadosToDay();
          this.getSearchPersonaBja();
        }, (e) => {
          this.mensajeBusqueda = e;
          swal.fire('Atención!', e, 'warning');
        });
    } else {
      swal.fire('Atención!', 'Debe proporcionar todos los datos requeridos', 'warning');
    }

  }

  abrirModal(mDesbancarizar) {
    this.data = new DataDesbancarizacionDto();
    
    this.resetCampos();
    this.ngModal.open(mDesbancarizar, this.modalOptions);
  }

  getAllDesbacarizadosToDay() {
    this.desbancarizados = []; 
    this.desbancarizacionService.getDesbancarizados().subscribe((response) => {
      this.desbancarizados = response;
    });
  }

  getAllDepartamentos() {
    this.departamentoService
      .getAllDepartamentosActivos()
      .subscribe((response) => {
        this.departamentos = response;
      });
  }

  getMotivosEstadoTrue() {
    this.motivoDesbancarizacionService
      .getAllMotivoEstadoTrue()
      .subscribe((response) => {
        this.motivos = response;
      });
  }

  resetCampos() {
    this.data = {
      departamento: null,
      fechaSolicitud: null,
      hojaDeRuta: null,
      motivo: null,
      nroDocumento: null,
      tipo: null
    }
  }

  close() {
    this.ngModal.dismissAll();
  }
}
