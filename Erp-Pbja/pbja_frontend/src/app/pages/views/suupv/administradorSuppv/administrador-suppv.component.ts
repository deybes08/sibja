import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Beneficiario } from '../../../../entities/bja/beneficiario';
import { Genero } from '../../../../entities/genero';
import { Pais } from '../../../../entities/pais';
import { TipoDocumento } from '../../../../entities/tipodocumento';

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

  constructor(
    private ngModal: NgbModal,
  ) { 
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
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
  }

  verDatos(item, datosBeneficiario) {
    this.tituloModal = "Verificar Datos de la Gestante";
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
