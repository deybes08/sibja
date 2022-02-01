import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { TipoDocumento } from '../../../entities/tipodocumento';
import { TipodocumentoService } from './tipodocumento.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-tipodocumento',
  templateUrl: './tipodocumento.component.html'
})
export class TipodocumentoComponent implements OnInit {

  tituloPanel: string = "TIPO DOCUMENTOS";
  tipoDocumentos: TipoDocumento[];
  tipoDocumento: TipoDocumento;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  buscar:string;
  estadoBoton: boolean;

  constructor(private tipoDocumentoService: TipodocumentoService, private ngModal:NgbModal) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
   }

  ngOnInit() {
    this.getAllTipoDocumentos();
    this.estadoBoton = true;
  }

  getAllTipoDocumentos() {
    this.tipoDocumentoService.getAllTipoDocumentos()
    .subscribe((response) => {
      this.tipoDocumentos = response;
      this.total = this.tipoDocumentos.length;
    });
  }

  amTipoDocumento(tipoDocumento, am){
    this.ngModal.open(am, this.modalOptions);    
    if (tipoDocumento !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.tipoDocumento = tipoDocumento;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.tipoDocumento = new TipoDocumento();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.tipoDocumentoService.createTipoDocumento(this.tipoDocumento)
      .subscribe((response) => {
        this.close();
        this.getAllTipoDocumentos();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.tipoDocumento.tipoDocumento}</b> : ${response.mensaje}`,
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
    this.tipoDocumentoService.updateTipoDocumento(this.tipoDocumento)
    .subscribe((response) => {
      this.close();
      this.getAllTipoDocumentos();
      swal.fire('Actualizacion', `<b>${response.tipoDocumento.tipoDocumento}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(tipoDocumento) {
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
        this.tipoDocumentoService.deleteTipoDocumento(tipoDocumento)
        .subscribe((response) => {
          this.getAllTipoDocumentos();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
