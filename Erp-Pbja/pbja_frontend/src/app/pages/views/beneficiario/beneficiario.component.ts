import { DatePipe } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { PersonaBJA } from '../../../entitiesSecondary/personaBJA';
import { PersonaBJAService } from '../personaBJA/personaBJA.service';
import swal from 'sweetalert2';
import { BuscarBeneficiario } from '../../../parametros/BuscarBeneficiario';
@Component({
  selector: 'app-beneficiario',
  templateUrl: './beneficiario.component.html'
})
export class BeneficiarioComponent implements OnInit {

  personasBja: PersonaBJA[];
  buscarBeneficiario: BuscarBeneficiario = new BuscarBeneficiario();
  
  tituloPanel: string = 'BENEFICIARIOS';
  nroDocumento: string = '';
  complemento: string = '';
  total: number = 0;
  fechaNacimiento: string = '';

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

  getBuscarBeneficiario() {

    let documento;

    if ( this.buscarBeneficiario.nroDocumento != '' && this.buscarBeneficiario.fechaNacimiento != '' ){
      if ( this.buscarBeneficiario.complemento != '') {
        documento = this.buscarBeneficiario.nroDocumento + '-' + this.buscarBeneficiario.complemento;
      }
      console.log('Parametros:', this.buscarBeneficiario);

      this.personaBjaService.getBuscarPersonaBja(this.buscarBeneficiario)
      .subscribe((response) => {
        this.personasBja = response;
        console.log('Personas:', this.personasBja);
        this.total = this.personasBja.length;
      });
    } else {
      swal.fire('Alerta!!', `<b>Los campos</b> : Número de documento y Fecha de nacimiento no deben estar vacios`, 'warning');
    }
  }

  calendarioModal (calendario) {
    this.ngModal.open(calendario, this.modalOptionsCalendario);    
  }

  cambioFecha(date){
    this.buscarBeneficiario.fechaNacimiento = this.pipe.transform(date, 'yyyy-MM-dd');
    this.ngModal.dismissAll();
  }

  closeCalendario() {
    this.fechaNacimiento = null;
    this.ngModal.dismissAll();
  }

  close() {
    this.ngModal.dismissAll();
  }
}
