import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';
import { TipoDocumentoSegip } from '../../../entities/tipoDocumentoSegip';
import { TipoDocumentoSegipService } from './tipo-documento-segip.service';

@Component({
  selector: 'app-tipo-documento-segip',
  templateUrl: './tipo-documento-segip.component.html',
  styles: []
})
export class TipoDocumentoSegipComponent implements OnInit {

  tituloPanel: string = "GENEROS";
  tipoDocumentoSegips: TipoDocumentoSegip[];
  tipoDocumentoSegip: TipoDocumentoSegip;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  buscar:string;
  estadoBoton: boolean;

  constructor(private tipoDocumentoSegipService: TipoDocumentoSegipService, private ngModal:NgbModal) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
  }

  ngOnInit() {
    this.getAllTipoDocumentoSegips();
    this.estadoBoton = true;
  }

  getAllTipoDocumentoSegips() {
    this.tipoDocumentoSegipService.getAllTipoDocumentoSegip()
    .subscribe((response) => {
      this.tipoDocumentoSegips = response;
      this.total = this.tipoDocumentoSegips.length;
    });
  }

  amTipoDocumentoSegip(tipoDocumentoSegip, am){
    this.ngModal.open(am, this.modalOptions);    
    if (tipoDocumentoSegip !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.tipoDocumentoSegip = tipoDocumentoSegip;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.tipoDocumentoSegip = new TipoDocumentoSegip();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.tipoDocumentoSegip.estado = true;
      this.tipoDocumentoSegipService.createTipoDocumentoSegip(this.tipoDocumentoSegip)
      .subscribe((response) => {
        this.close();
        this.getAllTipoDocumentoSegips();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.tipoDocumentoSegip.descripcion}</b> : ${response.mensaje}`,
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
    this.tipoDocumentoSegipService.updateTipoDocumentoSegip(this.tipoDocumentoSegip)
    .subscribe((response) => {
      this.close();
      this.getAllTipoDocumentoSegips();
      swal.fire('Actualizacion', `<b>${response.tipoDocumentoSegip.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(tipoDocumentoSegip) {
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
        this.tipoDocumentoSegipService.deleteTipoDocumentoSegip(tipoDocumentoSegip)
        .subscribe((response) => {
          this.getAllTipoDocumentoSegips();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
