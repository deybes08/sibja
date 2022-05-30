import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { TipoContrato } from '../../../entities/tipocontrato';
import { TipocontratoService } from './tipocontrato.service';
import swal from 'sweetalert2';
import { FuenteFinanciamiento } from '../../../entities/fuentefinanciamiento';

@Component({
  selector: 'app-tipocontrato',
  templateUrl: './tipocontrato.component.html'
})
export class TipocontratoComponent implements OnInit {

  tituloPanel: string = "TIPO CONTRATOS";
  tipoContratos: TipoContrato[];
  tipoContrato: TipoContrato;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  buscar:string;
  estadoBoton: boolean;
  fuenteFinanciamientos: FuenteFinanciamiento[];
  
  constructor(private tipoContratoService: TipocontratoService, private ngModal:NgbModal) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
  }

  ngOnInit() {
    this.getAllTipoContratos();
    this.estadoBoton = true;
  }

  getAllTipoContratos() {
    this.tipoContratoService.getAllTipoContrato()
    .subscribe((response) => {
      this.tipoContratos = response;
      this.total = this.tipoContratos.length;
    });
  }

  amTipoContrato(tipoContrato, am){
    this.ngModal.open(am, this.modalOptions);    
    if (tipoContrato !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.tipoContrato = tipoContrato;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.tipoContrato = new TipoContrato();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.tipoContrato.estado = true;
      this.tipoContratoService.createTipoContrato(this.tipoContrato)
      .subscribe((response) => {
        this.close();
        this.getAllTipoContratos();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.tipoContrato.tipoContrato}</b> : ${response.mensaje}`,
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
    this.tipoContratoService.updateTipoContrato(this.tipoContrato)
    .subscribe((response) => {
      this.close();
      this.getAllTipoContratos();
      swal.fire('Actualizacion', `<b>${response.tipoContrato.tipoContrato}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(tipoContrato) {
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
        this.tipoContratoService.deleteTipoContrato(tipoContrato)
        .subscribe((response) => {
          this.getAllTipoContratos();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
