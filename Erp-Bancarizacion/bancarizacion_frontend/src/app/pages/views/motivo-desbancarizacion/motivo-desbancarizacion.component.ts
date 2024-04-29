import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { MotivoDesbancarizacion } from '../../../entities/MotivoDesbancarizacion';
import { MotivoDesbancarizacionService } from './motivo-desbancarizacion.service';

@Component({
  selector: 'app-motivo-desbancarizacion',
  templateUrl: './motivo-desbancarizacion.component.html',
  styleUrls: ['./motivo-desbancarizacion.component.css']
})
export class MotivoDesbancarizacionComponent implements OnInit {

  tituloPanel: string = "GENEROS";
  motivosDesbancarizacion: MotivoDesbancarizacion[];
  motivoDesbancarizacion: MotivoDesbancarizacion;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  buscar:string = '';
  estadoBoton: boolean;
  http: any;

  constructor(
    private motivoDesbancarizacionService: MotivoDesbancarizacionService, 
    private ngModal:NgbModal
  ) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.getFindMotivosDesbancarizacion();
    this.estadoBoton = true;
  }

  getFindMotivosDesbancarizacion() {
    this.motivoDesbancarizacionService.getFindMotivoDesbacarizacion(
      this.buscar == '' ? '*' : this.buscar)
    .subscribe((response) => {
      this.motivosDesbancarizacion = response;
    });
  }

  amMotivoDesbancarizacion(motivoDesbancarizacion, am){
    this.ngModal.open(am, this.modalOptions);
    if (motivoDesbancarizacion !== undefined) {
      this.titulo = 'Editar motivo desbancarización';
      this.motivoDesbancarizacion = motivoDesbancarizacion;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo motivo desbancarización';
      this.motivoDesbancarizacion = new MotivoDesbancarizacion();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.motivoDesbancarizacionService.createMotivoDesbancarizacion(this.motivoDesbancarizacion)
      .subscribe((response) => {
        this.close();
        this.getFindMotivosDesbancarizacion();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.motivoDesbancarizacion.descripcion}</b> : ${response.mensaje}`,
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
    this.motivoDesbancarizacionService.updateMotivoDesbancarizacion(this.motivoDesbancarizacion)
    .subscribe((response) => {
      this.close();
      this.getFindMotivosDesbancarizacion();
      swal.fire('Actualizacion', `<b>${response.motivoDesbancarizacion.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(motivoDesbancarizacion) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, elimínalo!'
    })
    .then((result) => {
      if (result.value) {
        this.motivoDesbancarizacionService.deleteMotivoDesbancarizacion(motivoDesbancarizacion)
        .subscribe((response) => {
          this.getFindMotivosDesbancarizacion();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
