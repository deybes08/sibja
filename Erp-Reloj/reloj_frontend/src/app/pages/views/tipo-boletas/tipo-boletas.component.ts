import { Component, OnInit } from '@angular/core';
import { TipoBoleta } from '../../../entities/TipoBoleta';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { TipoBoletasService } from './tipo-boletas.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-tipo-boletas',
  templateUrl: './tipo-boletas.component.html',
  styleUrls: ['./tipo-boletas.component.css']
})
export class TipoBoletasComponent implements OnInit {

  tituloPanel: string = 'TIPOS DE BOLETAS';
  total: number = 0;
  nuevo: Boolean;
  titulo: string;
  estadoBoton: boolean;
  buscar: string;

  tipoBoleta: TipoBoleta = new TipoBoleta();
  tipoBoletas: TipoBoleta[];

  modalOptions: NgbModalOptions;

  constructor(
    private tipoBoletaService: TipoBoletasService, 
    private ngModal:NgbModal
  ) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.getAllTipoBoletas();
    this.estadoBoton = true;
  }

  getAllTipoBoletas() {
    this.tipoBoletaService.getAllTipoBoleta()
    .subscribe((response) => {
      this.tipoBoletas = response;
      this.total = this.tipoBoletas.length;
    });
  }

  create(): void {
      if ( this.estadoBoton == true){
        this.tipoBoletaService.createTipoBoleta(this.tipoBoleta)
        .subscribe((response) => {
          this.close();
          this.getAllTipoBoletas();
  
          swal.fire({
            title: 'Nuevo Registro',
            html:
            `<b>${response.tipoBoleta.descripcion}</b> : ${response.mensaje}`,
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
      this.tipoBoletaService.updateTipoBoleta(this.tipoBoleta)
      .subscribe((response) => {
        this.close();
        this.getAllTipoBoletas();
        swal.fire('Actualizacion', `<b>${response.horaIngreso.descripcion}</b> : ${response.mensaje}`, 'success');
      });
    }
  
    baja(tipoBoleta) {
      swal.fire({
        title: 'Alerta!!',
        text: '¿Estas seguro de dar de baja el registro?',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#00acac',
        cancelButtonColor: '#d33',
        confirmButtonText: 'Si, dar de baja!'
      })
      .then((result) => {
        if (result.value) {
          this.tipoBoletaService.bajaBoleta(tipoBoleta)
          .subscribe((response) => {
            this.getAllTipoBoletas();
            swal.fire('Mensaje:', `${response.mensaje}`, 'success');
          });
        }
      });
    }

    alta(tipoBoleta) {
      swal.fire({
        title: 'Alerta!!',
        text: '¿Estas seguro de dar de alta el registro?',
        icon: 'warning',
        showCancelButton: true,
        confirmButtonColor: '#00acac',
        cancelButtonColor: '#d33',
        confirmButtonText: 'Si, dar de alta!'
      })
      .then((result) => {
        if (result.value) {
          this.tipoBoletaService.altaBoleta(tipoBoleta)
          .subscribe((response) => {
            this.getAllTipoBoletas();
            swal.fire('Mensaje:', `${response.mensaje}`, 'success');
          });
        }
      });
    }

  amTipoBoleta(tipoBoleta, amTB){
      this.ngModal.open(amTB, this.modalOptions);
      if (tipoBoleta !== undefined) {
        this.titulo = 'Nuevo tipo de Boleta';
        this.tipoBoleta = tipoBoleta;
        this.nuevo = false;
      } else {
        this.titulo = 'Edición de tipo de Boleta';
        this.tipoBoleta = new TipoBoleta();
        this.nuevo = true;
      }
    }

    close(): void {
      this.ngModal.dismissAll();
    }
}
