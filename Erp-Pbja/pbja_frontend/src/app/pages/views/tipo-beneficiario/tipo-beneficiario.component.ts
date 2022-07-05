import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { TipoBeneficiario } from '../../../entities/TipoBeneficiario';
import { TipoBeneficiarioService } from './tipo-beneficiario.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-tipo-beneficiario',
  templateUrl: './tipo-beneficiario.component.html'
})
export class TipoBeneficiarioComponent implements OnInit {

  tiposBeneficiario: TipoBeneficiario[];
  tipoBeneficiario: TipoBeneficiario;

  tituloPanel: string = 'REGISTRO DE TIPOS DE BENEFICIARIOS';
  total: number = 0;
  titulo: string;
  nuevo: boolean;
  estadoBoton: boolean;

  modalOptions: NgbModalOptions;

  constructor(
    private tipoBeneficiarioService: TipoBeneficiarioService, 
    private ngModal:NgbModal
  ) { }

  ngOnInit() {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };

  }

  getAllTipoBeneficiarios() {
    this.tipoBeneficiarioService.getAllTipoBeneficiario()
    .subscribe((response) => {
      this.tiposBeneficiario = response;
      this.total = this.tiposBeneficiario.length;
    });
  }

  amTipoBeneficiario(tipoBeneficiario, am){
    this.ngModal.open(am, this.modalOptions);    
    if (tipoBeneficiario !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.tipoBeneficiario = tipoBeneficiario;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.tipoBeneficiario = new TipoBeneficiario();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.tipoBeneficiarioService.createTipoBeneficiario(this.tipoBeneficiario)
      .subscribe((response) => {
        this.close();
        this.getAllTipoBeneficiarios();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.tipoBeneficiario.descripcion}</b> : ${response.mensaje}`,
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
    this.tipoBeneficiarioService.updateTipoBeneficiario(this.tipoBeneficiario)
    .subscribe((response) => {
      this.close();
      this.getAllTipoBeneficiarios();
      swal.fire('Actualizacion', `<b>${response.gestion.gestion}</b> : ${response.mensaje}`, 'success');
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
