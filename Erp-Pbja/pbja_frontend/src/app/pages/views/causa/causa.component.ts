import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { Causa } from '../../../entities/causa.';
import { CausaService } from './causa.service';

@Component({
  selector: 'app-causa',
  templateUrl: './causa.component.html',
  styles: []
})
export class CausaComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  causas: Causa[];
  causa: Causa;
  nuevo: boolean;
  titulomodal: String;
  modalOptions: NgbModalOptions;
  estadoBoton: boolean = true;

  constructor(private causaService: CausaService, private ngModal: NgbModal) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina causa';
    this.getAllCausa();
  }

  getAllCausa() {
    this.causaService.getAllCausa()
    .subscribe((response) => {
      this.causas = response;
      console.log('causas:', this.causas);
    });
  }

  amCausa (causa, am) {
    this.ngModal.open(am, this.modalOptions);
    if (causa !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.causa = causa;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.causa = new Causa();
      this.nuevo = true;
    }
  }


  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;
      this.causaService.createCausa(this.causa)
      .subscribe((response) => {
        this.getAllCausa();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.causa.descripcionCausa}</b> : ${response.mensaje}`,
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
    this.causaService.updateCausa(this.causa)
    .subscribe((response) => {
      this.close();
      this.getAllCausa();
      swal.fire('Actualizacion', `<b>Causa</b> : ${response.mensaje}`, 'success');
    });
  }
  delete(causa) {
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
        this.causaService.deleteCausa(causa)
        .subscribe((response) => {
          this.getAllCausa();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close() {
    this.getAllCausa();
    this.ngModal.dismissAll();
  }

}
