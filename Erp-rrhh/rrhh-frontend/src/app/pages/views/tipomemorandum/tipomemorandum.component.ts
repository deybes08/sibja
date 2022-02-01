import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { TipoMemorandum } from '../../../entities/tipomemorandum';
import { TipomemorandumService } from './tipomemorandum.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-tipomemorandum',
  templateUrl: './tipomemorandum.component.html'
})
export class TipomemorandumComponent implements OnInit {

  tituloPanel: string = "TIPO MEMORANDUMS";
  tipoMemorandums: TipoMemorandum[];
  tipoMemorandum: TipoMemorandum;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  buscar:string;
  estadoBoton: boolean;
  
  constructor(private tipoMemorandumService: TipomemorandumService, private ngModal:NgbModal) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
   }

  ngOnInit() {
    this.estadoBoton = true;
    this.getAllTipoMemorandums();
  }

  getAllTipoMemorandums() {
    this.tipoMemorandumService.getAllTipoMemorandum()
    .subscribe((response) => {
      this.tipoMemorandums = response;
      this.total = this.tipoMemorandums.length;
    });
  }

  amTipoMemorandum(tipoMemorandum, am){
    this.ngModal.open(am, this.modalOptions);    
    if (tipoMemorandum !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.tipoMemorandum = tipoMemorandum;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.tipoMemorandum = new TipoMemorandum();
      this.nuevo = true;
    }
  }

  create(): void {
    if (this.estadoBoton == true){
      this.estadoBoton = false;
      this.tipoMemorandumService.createTipoMemorandum(this.tipoMemorandum)
      .subscribe((response) => {
        this.close();
        this.getAllTipoMemorandums();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.tipoMemorandum.descripcion}</b> : ${response.mensaje}`,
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
    this.tipoMemorandumService.updateTipoMemorandum(this.tipoMemorandum)
    .subscribe((response) => {
      this.close();
      this.getAllTipoMemorandums();
      swal.fire('Actualizacion', `<b>${response.tipoMemorandum.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(tipoMemorandum) {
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
        this.tipoMemorandumService.deleteTipoMemorandum(tipoMemorandum)
        .subscribe((response) => {
          this.getAllTipoMemorandums();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
