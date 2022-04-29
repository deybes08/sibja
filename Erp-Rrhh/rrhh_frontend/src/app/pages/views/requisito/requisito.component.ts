import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Requisito } from '../../../entities/requisito';
import { RequisitoService } from './requisito.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-requisito',
  templateUrl: './requisito.component.html'
})
export class RequisitoComponent implements OnInit {

  tituloPanel: string = "REQUISITOS";
  requisitos: Requisito[];
  requisito: Requisito;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  estadoBoton: boolean;

  constructor(private requisitoService: RequisitoService, private ngModal:NgbModal) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
  }

  ngOnInit() {
    this.estadoBoton = true;
    this.getAllRequisitos();
  }

  getAllRequisitos() {
    this.requisitoService.getAllRequisito()
    .subscribe((response) => {
      this.requisitos = response;
      this.total = this.requisitos.length;
    });
  }

  amRequisito(requisito, am){
    this.ngModal.open(am, this.modalOptions);    
    if (requisito !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.requisito = requisito;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.requisito = new Requisito();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.requisito.estado = true;
      this.requisitoService.createRequisito(this.requisito)
      .subscribe((response) => {
        this.close();
        this.getAllRequisitos();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.requisito.descripcion}</b> : ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            this.estadoBoton = true;
          }
        });
      });
    }
    
  }

  update(): void {
    this.requisitoService.updateRequisito(this.requisito)
    .subscribe((response) => {
      this.close();
      this.getAllRequisitos();
      swal.fire('Actualizacion', `<b>${response.requisito.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  activarRequisito(requisito) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Habilitara el Requisito!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Habilitar!'
    })
    .then((result) => {
      if (result.value) {
        this.requisito = requisito;
        this.requisito.estado = true;
        this.requisitoService.updateRequisito(this.requisito)
        .subscribe((response) => {
          this.getAllRequisitos();
          swal.fire('HABILITADO!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  anularRequisito(requisito) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Deshabilitara el Requisito!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Habilitar!'
    })
    .then((result) => {
      if (result.value) {
        this.requisito = requisito;
        this.requisito.estado = false;
        this.requisitoService.updateRequisito(this.requisito)
        .subscribe((response) => {
          this.getAllRequisitos();
          swal.fire('HABILITADO!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

}
