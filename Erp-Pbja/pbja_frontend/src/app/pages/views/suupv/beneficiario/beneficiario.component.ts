import { DatePipe } from "@angular/common";
import { Component, OnInit } from "@angular/core";
import { NgbDateStruct, NgbModal, NgbModalOptions, NgbDatepickerI18n, NgbDateParserFormatter } from "@ng-bootstrap/ng-bootstrap";
import swal from "sweetalert2";
import { Beneficiario } from "../../../../entities/bja/beneficiario";
import { BeneficiarioCondicion } from "../../../../entities/bja/beneficiarioCondicion";
import { Genero } from "../../../../entities/genero";
import { Pais } from "../../../../entities/pais";
import { AsignacionTitularSuppv } from "../../../../entities/suppv/asignacionTitularSuppv";
import { SucursalSedem } from "../../../../entities/suppv/sucursalSedemDTO";
import { TipoBeneficiario } from "../../../../entities/suppv/tipoBeneficiario";
import { TipoDocumento } from "../../../../entities/tipodocumento";
import { GeneroService } from "../../services/genero/genero.service";
import { PaisService } from "../../services/pais/pais.service";
import { TipoDocumentoService } from "../../services/tipo-documento/tipo-documento.service";
import { TipoBeneficiarioService } from "../tipo-beneficiario/tipo-beneficiario.service";
import { BeneficiarioService } from "./beneficiario.service";


import { I18n, CustomDatepickerI18nService, CustomDateParserFormatter } from './../../../../config/datepicker-i18n.module';
import { formatdatepicker } from "../../../../config/constantes";
import { GestanteSuppvDTO } from "../../../../entities/suppv/GestanteSuppvDTO";

@Component({
  selector: "app-beneficiario",
  templateUrl: "./beneficiario.component.html",
  providers: [
    I18n,{provide: NgbDatepickerI18n, useClass: CustomDatepickerI18nService},
    { provide: NgbDateParserFormatter, useClass: CustomDateParserFormatter }
  ]
})
export class BeneficiarioComponent implements OnInit {

  gestantesSuppv: GestanteSuppvDTO[];
  gestanteSuppv: GestanteSuppvDTO;
  buscarBeneficiario = {nroDocumento:'9095580', complemento:'', fechaNacimiento : '1990-12-01'};

  beneficiario: Beneficiario = new Beneficiario();
  tipoDocumentos: TipoDocumento[];
  generos: Genero[];
  paises: Pais[];
  pais: Pais;
  beneficiarios: Beneficiario[];
  beneficiarioCondicion: BeneficiarioCondicion;
  beneficiarioCondiciones: BeneficiarioCondicion[];
  tipoBeneficiario: TipoBeneficiario;
  AsignacionTitularesSuppv: AsignacionTitularSuppv[];
  asignacionTitularSuppv: AsignacionTitularSuppv;
  sucursalesSedem: SucursalSedem[];
  tituloPanel: string = "BENEFICIARIOS";
  tituloModalTitular: string = "ASIGNAR TITULAR";
  nroDocumento: string = "";
  complemento: string = "";
  total: number = 0;
  fechaNacimiento: string = "";
  tituloModal: string;
  nuevo: boolean;
  estadoBoton: boolean;
  fechaLimitInicio: NgbDateStruct;
  fechaLimitFin: NgbDateStruct;
  formatdatepicker = formatdatepicker;
  deshabilitar: boolean = true;
  verTablaBeneficiarios: boolean = false;
  verTablaCorresponsabilidadSuppv: boolean = false;
  verTablaGestantes: boolean = false;
  bloquearDatos: boolean = false;
  rutaAdministradorSuppv: any='/administradorSuppv';  
  modalOptions: NgbModalOptions;
  pipe: DatePipe;
  edadPersona: string;
  menorDeEdadMensaje: string = '';
  bloquearDatosPrioritarios: boolean= true;
  bloquearDatosPrioritariosTipoDocumento: boolean= true;
  mostrarComplemento: boolean;
  mostrarExtension: boolean;
  carga: Boolean = false;

  constructor(
    private ngModal: NgbModal,
    private beneficiarioService: BeneficiarioService,
    private tipoDocumentoService: TipoDocumentoService,
    private tipoBeneficiarioService: TipoBeneficiarioService,
    private generoService: GeneroService,
    private paisService: PaisService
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

    this.getAllTipoDocumentos();
    this.getAllGenero();
    this.getAllPais();
  }

  getBeneficiario() {
    this.buscarBeneficiario.fechaNacimiento = formatdatepicker(this.buscarBeneficiario.fechaNacimiento);
    this.beneficiarios = [];

    if (this.buscarBeneficiario.nroDocumento != "" && this.buscarBeneficiario.fechaNacimiento != undefined && this.buscarBeneficiario.fechaNacimiento != "") {
      this.carga = true;
      this.beneficiarioService.getGestanteV3(this.buscarBeneficiario).subscribe((response) => { 
        console.table(response);  
        this.carga = false;      
        this.beneficiarios= response.beneficiario; 
        this.total = response.beneficiario.length;
        this.edadPersona = response.edadCadena;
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
    console.log(item);
    this.tituloModal = "Verificar Datos de la Gestante";
    this.beneficiario = item;    
    this.ngModal.open(verificar, this.modalOptions);    
  }
}
