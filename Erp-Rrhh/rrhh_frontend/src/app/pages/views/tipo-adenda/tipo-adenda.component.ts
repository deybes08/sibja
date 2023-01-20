import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { TipoAdenda } from '../../../entities/TipoAdenda';
import { TipoAdendaService } from './tipo-adenda.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-tipo-adenda',
  templateUrl: './tipo-adenda.component.html'
})
export class TipoAdendaComponent implements OnInit {

  total: number = 0;
  modalOptions:NgbModalOptions;
  titulo:String;
  nuevo:Boolean;
  tituloPanel: string = 'ADENDAS';

  tipoAdenda: TipoAdenda;
  tipoAdendas: TipoAdenda[];

  constructor(
    private tipoAdendaService: TipoAdendaService, 
    private ngModal: NgbModal
  ) {
    this.modalOptions = {
      backdrop:'static',
      backdropClass:'customBackdrop',
      keyboard: false
    }
  }

  ngOnInit() {
    this.getallTipoAdendas();
  }

  getallTipoAdendas() {
    this.tipoAdendaService.getAllTipoAdendas()
    .subscribe((response) => {
      this.tipoAdendas = response;
      this.total = response.length;
    })
  }

  delete(tipoAdenda) {
    swal.fire({
      title: 'Estás seguro?',
      text: "¡darás de baja el registro!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de baja!'
    })
    .then((result) => {
      if (result.value) {
        tipoAdenda.estado = false;
        this.tipoAdendaService.updateTipoAdenda(tipoAdenda)
          .subscribe((response) => {
            this.getallTipoAdendas()
            swal.fire('Eliminado!', `${response.mensaje}`, 'success')
          })
      }
    })
  }

  habilitar(tipoAdenda) {
    swal.fire({
      title: 'Estás seguro?',
      text: "¡Darás de alta al registro!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de alta!'
    })
      .then((result) => {
        if (result.value) {
          tipoAdenda.estado = true;
          this.tipoAdendaService.updateTipoAdenda(tipoAdenda)
            .subscribe((response) => {
              this.getallTipoAdendas();
              swal.fire('Eliminado!', `${response.mensaje}`, 'success')
            })
        }
      })
  }

  amTipoAdenda(tipoAdenda, am){
    this.ngModal.open(am, this.modalOptions);
    if(tipoAdenda !== undefined){

      this.titulo='Edicion de tipo de adenda';
      this.tipoAdenda = tipoAdenda;
      this.nuevo = false;
    }else{
      this.titulo='Nueva Infraestructura';
      this.tipoAdenda = new TipoAdenda();
      this.nuevo = true;
    }
  }

  create(): void {
    this.tipoAdendaService.createTipoAdenda(this.tipoAdenda)
    .subscribe((response) => {
      this.getallTipoAdendas();
      this.ngModal.dismissAll();
      swal.fire('Nueva Infraestructura', `<b>${response.tipoAdenda.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  update(): void {
    this.tipoAdendaService.updateTipoAdenda(this.tipoAdenda)
    .subscribe((response) => {
      this.getallTipoAdendas();
      this.ngModal.dismissAll();
      swal.fire('Actualizacion Infraestructura', `<b>${response.tipoAdenda.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
