import { Component, OnInit, Input } from "@angular/core";
import { NgbDateStruct, NgbModal, NgbModalOptions, NgbDatepickerI18n, NgbDateParserFormatter } from "@ng-bootstrap/ng-bootstrap";
import swal from "sweetalert2";
import { Beneficiario } from "../../../../entities/bja/beneficiario";
import { Genero } from "../../../../entities/genero";
import { Pais } from "../../../../entities/pais";
import { TipoBeneficiario } from "../../../../entities/suppv/tipoBeneficiario";
import { TipoDocumento } from "../../../../entities/tipodocumento";
import { GeneroService } from "../../services/genero/genero.service";
import { PaisService } from "../../services/pais/pais.service";
import { TipoDocumentoService } from "../../services/tipo-documento/tipo-documento.service";
import { TipoBeneficiarioService } from "../tipo-beneficiario/tipo-beneficiario.service";
import { BeneficiarioService } from "./beneficiario.service";


import { I18n, CustomDatepickerI18nService, CustomDateParserFormatter } from './../../../../config/datepicker-i18n.module';
import { BuscarBeneficiario } from "../../../../entities/suppv/Parametros/buscarBeneficiario";
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';
import Swal from 'sweetalert2';
import { ReporteBeneficiariaService } from "../reporte/reporte-beneficiaria.service";
import { NgForm } from "@angular/forms";

@Component({
  selector: "app-beneficiario",
  templateUrl: "./beneficiario.component.html",
  providers: [
    I18n,{provide: NgbDatepickerI18n, useClass: CustomDatepickerI18nService},
    { provide: NgbDateParserFormatter, useClass: CustomDateParserFormatter }
  ],
  styles: [
    `nz-select {
      width: 100%;
    }`
  ]
})
export class BeneficiarioComponent implements OnInit {

  buscarBeneficiario: BuscarBeneficiario = new BuscarBeneficiario();

  beneficiario: Beneficiario = new Beneficiario();
  tipoDocumentos: TipoDocumento[];
  generos: Genero[];
  paises: Pais[];
  pais: Pais;
  beneficiarios: Beneficiario[];
  tipoBeneficiario: TipoBeneficiario;

  tituloPanel: string = "BENEFICIARIOS";
  total: number = 0;
  tituloModal: string;
  estadoBoton: boolean;
  fechaLimitInicio: NgbDateStruct;
  fechaLimitFin: NgbDateStruct;
  rutaAdministradorSuppv: any = '/administradorSuppv'; 
  modalOptions: NgbModalOptions;
  edadPersona: string;
  menorDeEdadMensaje: string;
  origen: string;
  carga: Boolean = false;
  verSubsidio: Boolean = false;
  verElementosComplemento: Boolean = false;
  verElementosExpedido: Boolean = false;
  verTablaBeneficiarios: Boolean = false;
  verElementosExtranjero: Boolean = false;
  cargandoReporte:boolean=false;
  reporteUrl: string;
  modalOptionsPdf: NgbModalOptions;
  tituloReporte: string = 'DATOS DE LA BENEFICIARIA';

<<<<<<< HEAD
  formularioEnviado = false;
=======
  @Input() formManagement: string;
>>>>>>> ernesto
  
  constructor(
    private ngModal: NgbModal,
    private beneficiarioService: BeneficiarioService,
    private tipoDocumentoService: TipoDocumentoService,
    private tipoBeneficiarioService: TipoBeneficiarioService,
    private generoService: GeneroService,
    private paisService: PaisService,
    private reporteBeneficiaria: ReporteBeneficiariaService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    };

    this.fechaLimitInicio = { year: Number(new Date().getFullYear()) - 100, month: 1, day: 1 };
    this.fechaLimitFin = { year: Number(new Date().getFullYear()) - 10, month: 12, day: 31 };
  }

  ngOnInit() {
    this.estadoBoton = true;
    if(this.formManagement == undefined) this.formManagement='';
  }

  getBeneficiario() {
    this.beneficiarios = [];

    if (this.buscarBeneficiario.nroDocumento != "" && this.buscarBeneficiario.fechaNacimiento != undefined) {
      this.carga = true;
      this.beneficiarioService.getGestanteV3(this.buscarBeneficiario)
      .subscribe((response) => { 
        if(response.origen == 'Postgres') {
          this.verSubsidio = true;
        } else {
          this.verSubsidio = false;
        }
  
        this.carga = false;      
        this.beneficiarios= response.beneficiario;
        this.total = response.beneficiario.length;
        this.edadPersona = response.edadCadena;
        this.menorDeEdadMensaje = response.menorDeEdadMensaje;
        this.origen = response.origen;

        if(response.repetido=='si'){
          swal.fire(
            "Alerta - Registro Repetido",
            `${response.mensaje}`,
            "warning"
          );
        }

      });
    }
    else {
      swal.fire(
        "Alerta!!",
        `<b>Los campos</b> : Número de documento y Fecha de nacimiento no deben estar vacios`,
        "warning"
      );
    }    
  }

  getAllTipoDocumentos() {
    this.tipoDocumentoService.getAllTipoDocumentos().subscribe((response) => {
      this.tipoDocumentos = response.filter(persona => persona.tipoDocumento != 'PASAPORTE');
    });
  }
  getAllTipoBeneficiarios() {
    this.tipoBeneficiarioService.getAllTipoBeneficiario().subscribe((response) => {
      this.tipoBeneficiario = response.filter(tipo => tipo.descripcion == 'GESTANTE')[0];
    });
  }

  getAllGenero() {
    this.generoService.getAllGenero().subscribe((response) => {
      this.generos = response;
    });
  }

  getAllPais() {
    this.paisService.getAllPais()
    .subscribe((response) => {
      this.paises = response;
    });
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

  close() {
    this.ngModal.dismissAll();
  }

  verificarGestante(item, verificar) {
    this.getAllTipoDocumentos();
    this.getAllGenero();
    this.getAllPais();
    this.tituloModal = "Verificar Datos de la Gestante";
    this.beneficiario = item;  

    if(this.origen!='Postgres') {
      this.beneficiario.tipoDocumento = null;
      this.beneficiario.pais = null;
      this.pais = null;
      this.beneficiario.pioc = null;
    } else {
      this.beneficiario = item;
    }

    this.beneficiario.complemento = '';
    this.beneficiario.extension = '';
    this.ngModal.open(verificar, this.modalOptions);   
  }

  validarCamposTipoDocumento(tipoDocumento) {

    let pais: Pais = {
      idPais: 23,
      descripcionPais: "BOLIVIA",
      estado: true,
      estadoRegistro: true
    };

    if(tipoDocumento.idTipoDocumento == 3){
      this.verElementosExtranjero=true;      
      this.beneficiario.pais = null;
      this.pais = null;
    }else{
      this.verElementosExtranjero=false;
      this.beneficiario.pais = pais;
      this.pais = pais;
    }

    if(tipoDocumento.idTipoDocumento == 1) {
      this.verElementosComplemento = true;
      this.verElementosExpedido = true;
    } else if(tipoDocumento.idTipoDocumento == 5 || tipoDocumento.idTipoDocumento == 4){
      this.verElementosComplemento = true;
      this.verElementosExpedido = false;
      this.beneficiario.extension = '';
    }else {
      this.verElementosComplemento = false;
      this.verElementosExpedido = false;
      this.beneficiario.complemento = '';
      this.beneficiario.extension = '';
    }
  }

  createBeneficiario(form: NgForm): void {
    this.getAllTipoDocumentos();
    this.getAllGenero();
    this.getAllPais();

    if (!this.formularioEnviado) {
      this.beneficiarioService.createBeneficiario(this.beneficiario).subscribe((response) => {
        this.ngModal.dismissAll();
        this.getBeneficiario();
        swal.fire(
          "Nuevo Registro",
          `<b>${response.beneficiario.nombres} ${response.beneficiario.primerApellido} ${response.beneficiario.segundoApellido!=null?response.beneficiario.segundoApellido:''} ${response.beneficiario.tercerApellido!=null?response.beneficiario.tercerApellido:'' } </b> : ${response.mensaje}`,
          "success"
        );
      }, (e) => {
        swal.fire("Alerta!", `<b>${e}`, "warning");
      });
    }
    this.formularioEnviado = true;
  }

  getCargarReporte(mPdf, item) {
    this.ngModal.open(mPdf, this.modalOptions);
    this.cargandoReporte = true;
    this.deletehijo(item);
  }

  deletehijo(item) {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteBeneficiaria(item);
  }

  getReporteBeneficiaria(item) {
    
    this.reporteBeneficiaria.getReporteBeneficiariaPdf(item.idpersona).pipe(
      catchError(e => {
        Swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargandoReporte = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/pdf'});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargandoReporte = false;
      this.visualizarReporte();
    });
  }

  visualizarReporte() {
    const reporte = document.createElement('embed');
    reporte.setAttribute('style', 'display:block;');
    reporte.src = this.reporteUrl;
    reporte.type = 'application/pdf';
    reporte.width = '100%';
    reporte.height = '600px';
    document.getElementById('pdfvizualizador').appendChild(reporte);
  }
}
