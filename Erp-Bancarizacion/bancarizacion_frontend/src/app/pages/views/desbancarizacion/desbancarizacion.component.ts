import { Component, OnInit } from '@angular/core';
import { DesbancarizacionService } from './desbancarizacion.service';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Seguimiento } from '../../../entities/seguimiento';
import { DataDesbancarizacionDto } from '../../../DTO/DataDesbancarizacionDto';
import { Persona } from '../../../entitiesSecondary/Persona';
import swal from "sweetalert2";
import { DataDesbancarizadosDTO } from '../../../DTO/DataDesbancarizadosDTO';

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

  seguimiento: Seguimiento = new Seguimiento();

  constructor(
    private desbancarizacionService: DesbancarizacionService,
    private ngModal: NgbModal, 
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

    this.desbancarizacionService.desbancarizar(this.data).subscribe((response) => {
      this.ngModal.dismissAll();
      swal.fire(
        "Nuevo Registro",
        `<b>DESBANCARIZACION</b> : ${response.mensaje}`,
        "success"
      );
      this.getAllDesbacarizadosToDay();
      this.getSearchPersonaBja();
    });
  }

  abrirModal(mDesbancarizar) {
    this.ngModal.open(mDesbancarizar, this.modalOptions);
  }

  getAllDesbacarizadosToDay() {
    this.desbancarizados = []; 
    this.desbancarizacionService.getDesbancarizados().subscribe((response) => {
      this.desbancarizados = response;
    });
  }

  close() {
    this.ngModal.dismissAll();
  }
}
