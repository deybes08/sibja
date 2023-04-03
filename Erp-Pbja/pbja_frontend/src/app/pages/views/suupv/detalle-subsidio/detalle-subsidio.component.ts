import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Paquete } from '../../../../entities/suppv/paquete';
import { Subsidio } from '../../../../entities/suppv/subsidio';

@Component({
  selector: 'app-detalle-subsidio',
  templateUrl: './detalle-subsidio.component.html',
  styleUrls: ['./detalle-subsidio.component.css']
})
export class DetalleSubsidioComponent implements OnInit {

  tituloPanel: string = 'Detalle Subsidio';
  tituloModalPaquete: string = 'Nuevo paquete';
  tituloFinalizarSubsidio: string = 'Finalizar subsidio'; 
  tituloSuspenderSubsidio: string = 'Suspender subsidio';

  paquete: Paquete;
  subsidio: Subsidio;

  modalOptions: NgbModalOptions;

  constructor(
    private ngModal:NgbModal
  ) { }

  ngOnInit() {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
  }

  amPaquete(paquete, mPaquete) {
    this.ngModal.open(mPaquete, this.modalOptions);

    if (paquete !== undefined) {
      this.paquete = paquete;
      this.tituloModalPaquete = 'Edición del paquete';
    } else {
      this.paquete = new Paquete();
      this.tituloModalPaquete = 'Nuevo paquete';
    }
  }

  finalizarSubsidio(subsidio, mFinalizar) {
    this.ngModal.open(mFinalizar, this.modalOptions);

    this.subsidio = subsidio;
  }

  suspenderSubsidio(subsidio, mSuspender) {
    this.ngModal.open(mSuspender, this.modalOptions);

    this.subsidio = subsidio;
  }

  close() {
    this.ngModal.dismissAll();
  }
}
