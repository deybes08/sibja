import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Genero } from '../../../../entities/genero';
import { Pais } from '../../../../entities/pais';
import { TipoDocumento } from '../../../../entities/tipodocumento';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';

@Component({
  selector: 'app-finalizado',
  templateUrl: './finalizado.component.html',
  styleUrls: ['./finalizado.component.css']
})
export class FinalizadoComponent implements OnInit {

  tituloPanel: string = "Finalizado";
  urlNuevoRegistro: string = "/inscripcionEmbarazo";
  urlVolver: any='/personaAutorizada'; 
  beneficiario:any={};
  modalOptions: NgbModalOptions;
  tituloModal:string;
  idpersona:number=Number(this.route.snapshot.paramMap.get("idpersona"));

  constructor(
    private ngModal: NgbModal,
    private route: ActivatedRoute,
    private beneficiarioService: BeneficiarioService
  ) { 
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    }; 
   }

  ngOnInit() {
    this.getBeneficiario();
  }

  getBeneficiario() {
    this.beneficiarioService.getBeneficiarioId(this.idpersona).subscribe((response) => {
      this.beneficiario = response.beneficiario;  
      this.beneficiario.menorDeEdadMensaje = response.menorDeEdadMensaje;
      this.beneficiario.edadPersona = response.edadPersona;
    });
  } 

  verDatos(item, datosBeneficiario) {
    this.tituloModal = "Datos de la Gestante";
    this.beneficiario = item;    
    this.ngModal.open(datosBeneficiario, this.modalOptions);    
  }
  
  close() {
    this.ngModal.dismissAll();
  }

  compararTipoDocumento(o1: TipoDocumento, o2: TipoDocumento): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idTipoDocumento === o2.idTipoDocumento;
  }

  compararGenero(o1: Genero, o2: Genero): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  compararPais(o1: Pais, o2: Pais): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idPais === o2.idPais;
  }
}
