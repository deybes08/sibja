import { Component, OnInit } from '@angular/core';
import { DesbancarizacionService } from './desbancarizacion.service';
import { Persona } from '../../../entities/persona';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Seguimiento } from '../../../entities/seguimiento';
import { DataDesbancarizacionDto } from '../../../DTO/DataDesbancarizacionDto';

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
  data: DataDesbancarizacionDto;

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
  }

  getSearchPersonaBja() {
    console.log('Ingreso al mentodo');
    this.mostrarTabla = false;
    this.cargando = false;
    this.mostrarMensaje = false;
    this.persona = new Persona();

    this.desbancarizacionService.getSearchPersonaBja(this.nroDocumento).subscribe((response) => {

      this.persona = response.persona;
      console.log('Dataaaaaa:', this.persona);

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

  abrirModal(mDesbancarizar) {
    this.ngModal.open(mDesbancarizar, this.modalOptions);
  }

  close() {
    this.ngModal.dismissAll();
  }
}
