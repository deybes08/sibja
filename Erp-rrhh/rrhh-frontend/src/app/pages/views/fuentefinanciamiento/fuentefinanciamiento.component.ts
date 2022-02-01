import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { FuenteFinanciamiento } from '../../../entities/fuentefinanciamiento';
import { FuentefinanciamientoService } from './fuentefinanciamiento.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-fuentefinanciamiento',
  templateUrl: './fuentefinanciamiento.component.html'
})
export class FuentefinanciamientoComponent implements OnInit {

  tituloPanel: string = "FUENTE FINANCIAMIENTOS";
  fuenteFinanciamientos: FuenteFinanciamiento[];
  fuenteFinanciamiento: FuenteFinanciamiento;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  buscar:string;
  estadoBoton: boolean;

  constructor(private fuenteFinanciamientoService: FuentefinanciamientoService, private ngModal:NgbModal) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
   }

  ngOnInit() {
    this.getAllFuenteFinanciamientos();
    this.estadoBoton = true;
  }

  getAllFuenteFinanciamientos() {
    this.fuenteFinanciamientoService.getAllFuenteFinanciamiento()
    .subscribe((response) => {
      this.fuenteFinanciamientos = response;
      this.total = this.fuenteFinanciamientos.length;
    });
  }

  amFuenteFinanciamiento(fuenteFinanciamiento, am){
    this.ngModal.open(am, this.modalOptions);    
    if (fuenteFinanciamiento !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.fuenteFinanciamiento = fuenteFinanciamiento;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.fuenteFinanciamiento = new FuenteFinanciamiento();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.fuenteFinanciamientoService.createFuenteFinanciamiento(this.fuenteFinanciamiento)
      .subscribe((response) => {
        this.close();
        this.getAllFuenteFinanciamientos();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.fuenteFinanciamiento.fuenteFinanciamiento}</b> : ${response.mensaje}`,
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
    this.fuenteFinanciamientoService.updateFuenteFinanciamiento(this.fuenteFinanciamiento)
    .subscribe((response) => {
      this.close();
      this.getAllFuenteFinanciamientos();
      swal.fire('Actualizacion', `<b>${response.fuenteFinanciamiento.fuenteFinanciamiento}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(genero) {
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
        this.fuenteFinanciamientoService.deleteFuenteFinanciamiento(genero)
        .subscribe((response) => {
          this.getAllFuenteFinanciamientos();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

}
