import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';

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
  tituloModal:string;
  modalOptions: NgbModalOptions;
  modalOptionsMd: NgbModalOptions;
  urlFinalizar: string='/paquete';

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
    this.tituloModal = "Datos de la Gestante";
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

}
