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
  beneficiario: Beneficiario = new Beneficiario();
  tituloModal:string='Datos Beneficiaria';
  modalOptions: NgbModalOptions;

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

  }

  // _poblarDatos(){
  //   this.beneficiario={
  //     "idpersona": 1083,
  //     "nroDocumento": 9095580,
  //     "complemento": "",
  //     "nombres": "SUSI  ",
  //     "primerApellido": "MAMANI",
  //     "segundoApellido": "TANTANI",
  //     "correoElectronico": "",
  //     "foto": null,
  //     "direccion": "LOS TIGRES",
  //     "fechaNacimiento": "1990-12-01",
  //     "extension": "LP",
  //     "genero": 1,
  //     "tipoDocumento": {
  //       "idTipoDocumento": 1,
  //       "tipoDocumento": "CEDULA DE IDENTIDAD"
  //     },
  //     "defuncion": false,
  //     "pais": {
  //       "idPais": 23,
  //       "descripcionPais": "BOLIVIA",
  //       "estado": true
  //     },
  //     "pioc": false,
  //     "tipoMigrado": "MADRE",
  //     "idBeneficiarioMigrado": 1872116696889000000,
  //     "codigoUnicoMigrado": 904962308,
  //     "codigoBeneficiario":"",
  //     "usuario":{

  //     }

  //   }
  // }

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
