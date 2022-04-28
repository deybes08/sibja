import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { CentroFormacion } from '../../../entities/centroformacion';
import { CentroformacionService } from './centroformacion.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-centroformacion',
  templateUrl: './centroformacion.component.html'
})
export class CentroformacionComponent implements OnInit {

  tituloPanel: string = "CENTRO DE FORMACION";
  centroFormaciones: CentroFormacion[];
  centroFormacion: CentroFormacion;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  estadoBoton: boolean;

  constructor(private centroFormacionService: CentroformacionService, private ngModal:NgbModal) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
   }

  ngOnInit() {
    this.estadoBoton = true;

    this.getAllCentroFormaciones();
  }

  getAllCentroFormaciones() {
    this.centroFormacionService.getAllCentroFormacion()
    .subscribe((response) => {
      this.centroFormaciones = response;
      this.total = this.centroFormaciones.length;
    });
  }

  amCentroFormacion(centroFormacion, am){
    this.ngModal.open(am, this.modalOptions);    
    if (centroFormacion !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.centroFormacion = centroFormacion;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.centroFormacion = new CentroFormacion();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.centroFormacionService.createCentroFormacion(this.centroFormacion)
      .subscribe((response) => {
        this.close();
        this.getAllCentroFormaciones();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.centroFormacion.centroFormacion}</b> : ${response.mensaje}`,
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
    this.centroFormacionService.updateCentroFormacion(this.centroFormacion)
    .subscribe((response) => {
      this.close();
      this.getAllCentroFormaciones();
      swal.fire('Actualizacion', `<b>${response.centroFormacion.centroFormacion}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(centroFormacion) {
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
        this.centroFormacionService.deleteCentroFormacion(centroFormacion)
        .subscribe((response) => {
          this.getAllCentroFormaciones();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
