import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Beneficiario } from '../../../../entities/bja/beneficiario';
import { Genero } from '../../../../entities/genero';
import { Pais } from '../../../../entities/pais';
import { TipoDocumento } from '../../../../entities/tipodocumento';
import { PersonaService } from '../../services/persona/persona.service';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';

@Component({
  selector: 'app-persona-autorizada',
  templateUrl: './persona-autorizada.component.html',
  styleUrls: ['./persona-autorizada.component.css']
})
export class PersonaAutorizadaComponent implements OnInit {

  tituloPanel: string = "Persona Autorizada";
  url: string = "/finalizado";
  urlVolver: any='/registroControlPaquete'; 
  pregunta : boolean=true;
  total: number=0;
  buscarBeneficiario :any={};
  cargando:boolean=false;
  beneficiarios: Beneficiario[];
  beneficiario:any={};
  nuevaPersona:any={};
  modalOptions: NgbModalOptions;
  modalOptionsMd: NgbModalOptions;
  tituloModal:string;
  idpersona:number=Number(this.route.snapshot.paramMap.get("idpersona"));
  personasAutorizadas: any = [];
  personaAutorizadaElegida: any = {};
  buscadorActivo:boolean=false;

  constructor(
    private ngModal: NgbModal,
    private route: ActivatedRoute,
    private beneficiarioService: BeneficiarioService,
    private personaService: PersonaService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    }; 
    this.modalOptionsMd = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "md",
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

  buscarPersonaAutorizada() {
    this.buscadorActivo= true;
    this.cargando= true;
    this.personasAutorizadas= [];   
    if (this.buscarBeneficiario.nroDocumento != "" && this.buscarBeneficiario.fechaNacimiento != undefined) {
      this.personaService.buscarPersonaAutorizada(this.buscarBeneficiario).subscribe((response) => {
        this.personasAutorizadas= response;
        this.cargando=false;
      });
    }
    
  } 

  buscador(){
    this.pregunta = false;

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

  confirmarPersonaModal(item, confirmarPersonaAutorizada){
    this.personaAutorizadaElegida = item;
    this.tituloModal = "Confirmar Nueva Persona";    
    this.ngModal.open(confirmarPersonaAutorizada, this.modalOptionsMd);  
  }

  nuevoRegistroPersonaAutorizada(nuevePersonaAutorizada){    
    this.tituloModal = "Nueva Persona Autorizada";    
    this.ngModal.open(nuevePersonaAutorizada, this.modalOptions);    
  }
}
