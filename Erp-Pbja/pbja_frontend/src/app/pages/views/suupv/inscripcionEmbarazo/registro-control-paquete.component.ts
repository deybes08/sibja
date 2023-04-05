import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Inscripcion } from '../../../../entities/bja/inscripcion';
import { Genero } from '../../../../entities/genero';
import { Pais } from '../../../../entities/pais';
import { TipoDocumento } from '../../../../entities/tipodocumento';

@Component({
  selector: 'app-registro-control-paquete',
  templateUrl: './registro-control-paquete.component.html',
  styleUrls: ['./registro-control-paquete.component.css']
})
export class RegistroControlPaqueteComponent implements OnInit {

  tituloPanel: string = "Registro de Control y Paquete";
  url: string = "/personaAutorizada";
  urlVolver: any='/inscripcionEmbarazo'; 
  inscripcion: any={};
  establecimientos: any = {};
  beneficiario:any={};
  modalOptions: NgbModalOptions;
  modalOptionsMd: NgbModalOptions;
  tituloModal:string;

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
    this._obtenerEmbarazo();
    this._listarEstablecimiento();
    this.inscripcion.numero_formulario = 897411;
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

  _obtenerEmbarazo(){
    this.inscripcion = {idEmbarazo:1, numero_embarazo:2, fecha_inscripcion:'2011-07-01', fecha_ultima_menstruacion:'2010-11-20', fecha_ultimo_parto:'', talla:'150', tipo_embarazo:'', fecha_ultimo_control:'2011-10-20'};
  }

  _listarEstablecimiento(){
    this.establecimientos= [
      {
        "idCentroSalud": 4103,
        "nombreCentroSalud": "C.S. LAS DELICIAS CENTRAL",
        "codigo": "200847",
        "telefono": "",
        "direccion": "CALLE SAN JOSE, ESQ TIPUANI",
        "estado": true,
        "latitud": "",
        "longitud": "",
        "municipio": {
          "idMunicipio": 30,
          "descripcion": "LA PAZ",
          "estado": true,
          "codigo": "20101",
          "provincia": {
            "idProvincia": 1,
            "descripcion": "MURILLO",
            "estado": true,
            "codigo": "0201",
            "departamento": {
              "idDepartamento": 1,
              "estado": true,
              "descripcion": "LA PAZ",
              "codigo": "02",
              "latitud": "-16.4966348012818",
              "longitud": "-68.1274974346161",
              "zoom": 13
            }
          }
        }
      },
      {
        "idCentroSalud": 3990,
        "nombreCentroSalud": "C.S. HOGAR VIRGEN DE FATIMA",
        "codigo": "200814",
        "telefono": "",
        "direccion": "CALE 3 OBRAJES ESQ. CALLE ORMA",
        "estado": true,
        "latitud": "",
        "longitud": "",
        "municipio": {
          "idMunicipio": 30,
          "descripcion": "LA PAZ",
          "estado": true,
          "codigo": "20101",
          "provincia": {
            "idProvincia": 1,
            "descripcion": "MURILLO",
            "estado": true,
            "codigo": "0201",
            "departamento": {
              "idDepartamento": 1,
              "estado": true,
              "descripcion": "LA PAZ",
              "codigo": "02",
              "latitud": "-16.4966348012818",
              "longitud": "-68.1274974346161",
              "zoom": 13
            }
          }
        }
      },
      {
        "idCentroSalud": 3973,
        "nombreCentroSalud": "C.S. INTERCULTURAL BARTOLINA SISA",
        "codigo": "200811",
        "telefono": "",
        "direccion": "",
        "estado": true,
        "latitud": "",
        "longitud": "",
        "municipio": {
          "idMunicipio": 30,
          "descripcion": "LA PAZ",
          "estado": true,
          "codigo": "20101",
          "provincia": {
            "idProvincia": 1,
            "descripcion": "MURILLO",
            "estado": true,
            "codigo": "0201",
            "departamento": {
              "idDepartamento": 1,
              "estado": true,
              "descripcion": "LA PAZ",
              "codigo": "02",
              "latitud": "-16.4966348012818",
              "longitud": "-68.1274974346161",
              "zoom": 13
            }
          }
        }
      }
    ];

  }
  
  anular(anularInscripcion) {
    this.tituloModal = "Anular Inscripción";   
    this.ngModal.open(anularInscripcion, this.modalOptionsMd);    
  }

  closeAnular() {
    this.ngModal.dismissAll();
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

  registraAnulacion(){

  }

}
