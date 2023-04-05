import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Beneficiario } from '../../../../entities/bja/beneficiario';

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
  beneficiario:any={};
  tituloModal:string;
  modalOptions: NgbModalOptions;
  modalOptionsMd: NgbModalOptions;
  beneficiarioNuevo:any={};

  constructor(
    private ngModal: NgbModal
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
    this._poblarDatos();
  }

  buscador(){
    this.pregunta = false;

  }

  _poblarDatos(){
    this.beneficiario={
     "idpersona": 1083,
     "nroDocumento": 9095580,
     "complemento": "",
     "nombres": "SUSI  ",
     "primerApellido": "MAMANI",
     "segundoApellido": "TANTANI",
     "tercerApellido": "",
     "correoElectronico": "",
     "foto": null,
     "telefono": null,
     "celular": 0,
     "direccion": "LOS TIGRES",
     "fechaNacimiento": "1980-12-01",
     "tipoSangre": null,
     "extension": "LP",
     "genero": {
       "idParametrica": 1,
       "descripcion": "FEMENINO",
       "estado": true
     },
     "tipoDocumento": {
       "idTipoDocumento": 1,
       "tipoDocumento": "CEDULA DE IDENTIDAD",
     },
     "defuncion": false,
     "pais": {
       "idPais": 23,
       "descripcionPais": "BOLIVIA",
       "estado": true
     },
     "pioc": false,
     "tipoMigrado": "MADRE",
     "idBeneficiarioMigrado": 1872116696889000000,
     "codigoUnicoMigrado": 904962308,
     "edadPersona":"43 años y 3 meses",
     "menorDeEdadMensaje":"BENEFICIARIA MAYOR DE EDAD"
   }   
  };

  verDatos(item, datosBeneficiario) {
    this.tituloModal = "Verificar Datos de la Gestante";
    this.beneficiario = item;    
    this.ngModal.open(datosBeneficiario, this.modalOptions);    
  }

  close() {
    this.ngModal.dismissAll();
  }

  anular(anularInscripcion) {
    this.tituloModal = "Anular Inscripción";   
    this.ngModal.open(anularInscripcion, this.modalOptionsMd);    
  }

  nuevaPersonaAutorizada(nuevoRegistro) {
    this.tituloModal = "Nueva Persona Autorizada";
    this.beneficiarioNuevo = {};    
    this.ngModal.open(nuevoRegistro, this.modalOptions);    
  }

  confirmarPersonaAutorizada(confirmarPersona, item) {
    this.tituloModal = "Confirmar Persona Autorizada";
    this.beneficiarioNuevo = item;    
    this.ngModal.open(confirmarPersona, this.modalOptionsMd);    
  }


}
