import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Beneficiario } from '../../../../entities/bja/beneficiario';
import { Genero } from '../../../../entities/genero';
import { Pais } from '../../../../entities/pais';
import { TipoDocumento } from '../../../../entities/tipodocumento';
import { ActivatedRoute } from "@angular/router";
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { SubsidioService } from '../../services/subsidio/subsidio.service';

@Component({
  selector: 'app-administrador-suppv',
  templateUrl: './administrador-suppv.component.html',
  styleUrls: []
})
export class AdministradorSuppvComponent implements OnInit {

  tituloPanel: string = "Administrador SUPPV";
  urlNuevoRegistro: string = "/inscripcionEmbarazo";
  urlVerSubsidio: string = "/";
  beneficiario: any;
  tituloModal:string='Datos Beneficiaria';
  modalOptions: NgbModalOptions;
  urlVolver: any='/beneficiario'; 
  subsidioActivo:boolean=false;
  idpersona:number=Number(this.route.snapshot.paramMap.get("idpersona"));

  constructor(
    private ngModal: NgbModal,
    private route: ActivatedRoute,
    private beneficiarioService: BeneficiarioService,
    private subsidioService: SubsidioService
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
    this.verificarSubsidioActivo();
  }

  getBeneficiario() {
    this.beneficiarioService.getBeneficiarioId(this.idpersona).subscribe((response) => {
      this.beneficiario = response.beneficiario;  
      this.beneficiario.menorDeEdadMensaje = response.menorDeEdadMensaje;
      this.beneficiario.edadPersona = response.edadPersona;
    });
  }  

  verificarSubsidioActivo() {
    this.subsidioService.verificarSubsidio(this.idpersona).subscribe((response) => {
      if(response.length>0){
        this.subsidioActivo=true;
      }      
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
