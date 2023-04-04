import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Inscripcion } from '../../../../entities/bja/inscripcion';
import { Genero } from '../../../../entities/genero';
import { Pais } from '../../../../entities/pais';
import { TipoDocumento } from '../../../../entities/tipodocumento';

@Component({
  selector: 'app-inscripcion-embarazo',
  templateUrl: './inscripcion-embarazo.component.html',
  styleUrls: ['./inscripcion-embarazo.component.css']
})
export class InscripcionEmbarazoComponent implements OnInit {

  tituloPanel: string = "Inscripción Embarazo";
  url: string = "/registroControlPaquete";
  urlVolver: any='/administradorSuppv';  
  embarazoEncontrado:boolean=false;
  inscripcion: Inscripcion= new Inscripcion();
  verCronograma:boolean=false;
  beneficiario: any;
  modalOptions: NgbModalOptions;
  tituloModal:string='Datos Beneficiaria';
  embarazos: any=[];
  cronograma:any=[];

  constructor(
    private ngModal: NgbModal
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
    this._listarEmbarazos();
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

  _listarEmbarazos(){
    this.embarazos = [
      {idEmbarazo:1, numero_embarazo:2, fecha_inscripcion:'2011-07-01', fecha_ultima_menstruacion:'2010-11-20', fecha_ultimo_parto:'', talla:'150', tipo_embarazo:'', fecha_ultimo_control:'2011-10-20'},
      {idEmbarazo:2, numero_embarazo:3, fecha_inscripcion:'2020-10-25', fecha_ultima_menstruacion:'2020-07-01', fecha_ultimo_parto:'', talla:'150', tipo_embarazo:'', fecha_ultimo_control:'2020-08-15'},
    ]
  }

  _generarCronograma(){
    this.cronograma = [
      {"paquete": 1, "desde": "01/07/2011", "fechaControl": "", "hasta": "05/04/2017"},
      {"paquete": 2, "desde": "01/07/2011", "fechaControl": "", "hasta": "05/04/2017"},
      {"paquete": 3, "desde": "01/07/2011", "fechaControl": "", "hasta": "05/04/2017"},
      {"paquete": 4, "desde": "01/07/2011", "fechaControl": "20/11/2010", "hasta": "05/04/2017"}
    ]
  }
 
  elegirEmbarazo(item){
    this.embarazoEncontrado= true;
    this.inscripcion= item;
  }

  cancelarEmbarazoElegido(){
    this.embarazoEncontrado= false;
    this.verCronograma=false;
  }

  verificarFechaControl(){
    this.verCronograma=true;
    this._generarCronograma();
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
