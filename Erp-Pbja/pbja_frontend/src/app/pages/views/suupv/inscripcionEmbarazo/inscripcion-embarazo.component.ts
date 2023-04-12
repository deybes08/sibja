import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Inscripcion } from '../../../../entities/bja/inscripcion';
import { Genero } from '../../../../entities/genero';
import { Pais } from '../../../../entities/pais';
import { TipoDocumento } from '../../../../entities/tipodocumento';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';

@Component({
  selector: 'app-inscripcion-embarazo',
  templateUrl: './inscripcion-embarazo.component.html',
  styleUrls: ['./inscripcion-embarazo.component.css']
})
export class InscripcionEmbarazoComponent implements OnInit {

  tituloPanel: string = "Habilitación Embarazo";
  url: string = "/registroControlPaquete";
  urlVolver: any='/administradorSuppv';  
  embarazoEncontrado:boolean=false;
  inscripcion: Inscripcion= new Inscripcion();
  verCronograma:boolean=false;
  beneficiario: any={};
  modalOptions: NgbModalOptions;
  tituloModal:string='Datos Beneficiaria';
  embarazos: any=[];
  cronograma:any=[];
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
    this._listarEmbarazos();
  }

  getBeneficiario() {
    this.beneficiarioService.getBeneficiarioId(this.idpersona).subscribe((response) => {
      this.beneficiario = response.beneficiario;  
      this.beneficiario.menorDeEdadMensaje = response.menorDeEdadMensaje;
      this.beneficiario.edadPersona = response.edadPersona;
    });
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
