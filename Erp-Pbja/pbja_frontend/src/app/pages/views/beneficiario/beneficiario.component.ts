import { DatePipe } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { PersonaBJAService } from '../personaBJA/personaBJA.service';

@Component({
  selector: 'app-beneficiario',
  templateUrl: './beneficiario.component.html'
})
export class BeneficiarioComponent implements OnInit {
  
  tituloPanel: string = 'BENEFICIARIOS';
  nroDocumento: string;
  complemento: string;
  total: number = 0;
  fechaNacimiento: string;

  modalOptionsCalendario: NgbModalOptions;
  pipe: DatePipe;

  constructor(
    private ngModal: NgbModal,
    private personaBjaService: PersonaBJAService
  ) {
    this.modalOptionsCalendario = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: "sm",
    };
  }

  ngOnInit() {
    this.pipe = new DatePipe('en-US');
  }

  calendarioModal (calendario) {
    this.ngModal.open(calendario, this.modalOptionsCalendario);    
  }

  cambioFecha(date){
    this.fechaNacimiento = this.pipe.transform(date, 'yyyy-MM-dd');
    this.ngModal.dismissAll();
  }

  close() {
    this.ngModal.dismissAll();
  }
}
