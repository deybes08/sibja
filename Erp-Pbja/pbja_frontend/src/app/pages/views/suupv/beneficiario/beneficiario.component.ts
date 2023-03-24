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
import { AsignacionTitularSuppvService } from "../../services/asignacion-titular-suppv/asignacion-titular-suppv.service";
import { BeneficiarioCondicionService } from "../../services/beneficiario-condicion/beneficiario-condicion.service";
import { CorresponsabilidadSuppvService } from "../../services/corresponsabilidad-suppv/corresponsabilidad-suppv.service";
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
  providers: [I18n,
                {provide: NgbDatepickerI18n, useClass: CustomDatepickerI18nService},
                { provide: NgbDateParserFormatter, useClass: CustomDateParserFormatter }
              ]
})
export class BeneficiarioComponent implements OnInit {

  //personasBja: PersonaBJA[];
  gestantesSuppv: GestanteSuppvDTO[];
  gestanteSuppv: GestanteSuppvDTO;
  buscarBeneficiario = {nroDocumento:'', complemento:'',fechaNacimiento : undefined};

  beneficiario: Beneficiario = new Beneficiario();
  tipoDocumentos: TipoDocumento[];
  generos: Genero[];
  paises: Pais[];
  pais: Pais;
  beneficiarios: Beneficiario[];
  //corresponsabilidadesSuppv: CorresponsabilidadSuppv[];
  beneficiarioCondicion: BeneficiarioCondicion;
  beneficiarioCondiciones: BeneficiarioCondicion[];
  tipoBeneficiario: TipoBeneficiario;
  AsignacionTitularesSuppv: AsignacionTitularSuppv[];
  //tutoresSubsidioAsignados: TutorSubsidioAsignados[];
  //tutorSubsidioAsignados: TutorSubsidioAsignados;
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
  rutaAdministradorSuppv: any;  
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
    private corresponsabilidadSuppvService: CorresponsabilidadSuppvService,
    private tipoDocumentoService: TipoDocumentoService,
    private tipoBeneficiarioService: TipoBeneficiarioService,
    private beneficiarioCondicionService: BeneficiarioCondicionService,
    private generoService: GeneroService,
    private asignacionTitularSuppvService: AsignacionTitularSuppvService,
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
    this.pipe = new DatePipe("en-US");
    this.estadoBoton = true;

    this.rutaAdministradorSuppv = '/administradorSuppv';

    //revisar
   /* this.getAllTipoDocumentos();
    this.getAllGenero();
    this.getAllPais();
    this.getAllTipoBeneficiarios();*/
  }

  getBeneficiario() {
    this.buscarBeneficiario.fechaNacimiento = formatdatepicker(this.buscarBeneficiario.fechaNacimiento);

    this.beneficiarios = [];
   // this.tutoresSubsidioAsignados = new Array<TutorSubsidioAsignados>();
    this.verTablaGestantes = false;
    this.verTablaBeneficiarios = false;
    this.gestantesSuppv = [];
   // this.tutoresSubsidioAsignados = [];

    if (this.buscarBeneficiario.nroDocumento != "" && this.buscarBeneficiario.fechaNacimiento != undefined) {
      this.carga = true;
      this.beneficiarioService.getBeneficiarioPostgres(this.buscarBeneficiario)
      .subscribe((response) => { 
        if(response.length > 0){
          this.carga = false;
          this.beneficiarios = response;
          
         /* var tutorSubsidioAsignados = new TutorSubsidioAsignados();
          this.beneficiarios.forEach(element => {
            tutorSubsidioAsignados.beneficiario = element;
            this.asignacionTitularSuppvService.getAsignacionTitularSuppvIdBeneficiario(element.idpersona)
            .subscribe((response) => {
              tutorSubsidioAsignados.asignacionSuppv = response;

              this.tutoresSubsidioAsignados.push(tutorSubsidioAsignados);
              
            });
          });*/

          this.buscarBeneficiario.nroDocumento = '';
          this.buscarBeneficiario.complemento = '';
          this.total = response.length
          this.verTablaBeneficiarios = true;
          this.verTablaGestantes = false;
        } 
        else {
          this.total = 0;
          this.getBuscarBeneficiario();
          this.verTablaBeneficiarios = false;
          this.verTablaGestantes = true;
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

  getBuscarBeneficiario() {
    this.beneficiarioService.getGestanteSqlServer(this.buscarBeneficiario)
      .subscribe((response) => {
        if(response.repetido == "si"){
          this.estadoBoton = false;
          swal.fire('Alerta', response.mensaje, 'warning');
        } else {
          this.estadoBoton = true;
        }
        this.carga = false;
        this.gestantesSuppv = response.gestanteSuppv;
      });
  }

  verificarGestante(gestante, verificar) {
    this.gestanteSuppv = gestante;
    this.asignarValor();
    
    var pEdad = this.calculoEdad(this.gestanteSuppv.fechaNacimiento);
    this.edadPersona = pEdad;
    this.ngModal.open(verificar, this.modalOptions);
    this.tituloModal = "Verificar Datos de la Gestante";

    this.bloquearDatos = true;
    this.bloquearDatosPrioritarios = true;
    this.bloquearDatosPrioritariosTipoDocumento = true;
    
    this.nuevo = false;
  }

  datosGestante(beneficiario, verificar) {
   /* this.beneficiario = beneficiario;
    this.validarCamposTipoDocumento(this.beneficiario.tipoDocumento);
    var pEdad = this.calculoEdad(this.beneficiario.fechaNacimiento);
    this.edadPersona = pEdad;
    this.ngModal.open(verificar, this.modalOptions);
    this.tituloModal = "Datos de la Gestante";

    this.bloquearDatos = false;
    this.nuevo = true;*/
  }

  asignarValor() {
   /* this.beneficiario.celular = this.gestanteSuppv.celular!=''?Number(this.gestanteSuppv.celular):0;
    this.beneficiario.complemento = this.gestanteSuppv.complemento;
    this.beneficiario.defuncion = this.gestanteSuppv.defuncion;
    this.beneficiario.nroDocumento = this.gestanteSuppv.documentoIdentidad;
    this.beneficiario.correoElectronico = this.gestanteSuppv.email == null?"":this.gestanteSuppv.email;
    this.beneficiario.fechaNacimiento = this.gestanteSuppv.fechaNacimiento;
    this.beneficiario.primerApellido = this.gestanteSuppv.primerApellido;
    this.beneficiario.segundoApellido = this.gestanteSuppv.segundoApellido;
    this.beneficiario.tercerApellido = this.gestanteSuppv.tercerApellido;
    this.beneficiario.nombres =
      this.gestanteSuppv.primerNombre +
      " " +
      this.gestanteSuppv.segundoNombre +
      " " +
      this.gestanteSuppv.tercerNombre;
    this.beneficiario.direccion = this.gestanteSuppv.localidadNacimiento == null?"":this.gestanteSuppv.localidadNacimiento;
    this.beneficiario.tipoMigrado = this.gestanteSuppv.tipo;
    this.beneficiario.codigoUnicoMigrado = this.gestanteSuppv.codigoUnico;
    this.beneficiario.idBeneficiarioMigrado = this.gestanteSuppv.id;
    this.beneficiario.genero = this.generos.filter(genero => genero.descripcion == "FEMENINO")[0];
    this.beneficiario.pais = this.paises.filter(pais => pais.descripcionPais == "BOLIVIA")[0];
    this.beneficiario.pioc = false;

    switch (this.gestanteSuppv.expedido) {
      case 'QR':
        this.beneficiario.tipoDocumento = 
          this.tipoDocumentos.filter(persona => persona.tipoDocumento == 'CEDULA DE IDENTIDAD CODIGO QR')[0];
        break;
      case 'EXT':
        this.beneficiario.tipoDocumento = 
          this.tipoDocumentos.filter(persona => persona.tipoDocumento == 'CEDULA DE IDENTIDAD EXTRANJERA')[0];
        break;
      case 'CH':
      case 'LP':
      case 'CB':
      case 'OR':
      case 'PT':
      case 'TJ':
      case 'SC':
      case 'BE':
      case 'PD':
        this.beneficiario.tipoDocumento = 
          this.tipoDocumentos.filter(persona => persona.tipoDocumento == 'CEDULA DE IDENTIDAD')[0];
        this.beneficiario.extension = this.gestanteSuppv.expedido;
        break;
      default:
        break;
    }
    this.validarCamposTipoDocumento(this.beneficiario.tipoDocumento);*/
  }

  buscarCorresponsabilidad(beneficiario){
   /* if(beneficiario != undefined){
      this.corresponsabilidadSuppvService.getbuscaGestanteSuppvCorresponsabilidad(beneficiario.idBeneficiarioMigrado)
      .subscribe((response) => {

        this.corresponsabilidadesSuppv = response;
        this.verTablaCorresponsabilidadSuppv = true;
      });
    }*/
  }

  createBeneficiario(): void {
   /* if ( this.estadoBoton ) {
      this.estadoBoton = false;

      this.beneficiario.correoElectronico = '';
      if(this.beneficiario.tercerApellido == null){
        this.beneficiario.tercerApellido = "";
      }
      
      this.beneficiarioService.createBeneficiario(this.beneficiario)
      .subscribe((response) => {
        this.beneficiario = response.beneficiario;
        this.beneficiarioCondicion = new BeneficiarioCondicion();
        this.beneficiarioCondicion.beneficiario = this.beneficiario;
        this.beneficiarioCondicion.estado = true;
        this.beneficiarioCondicion.tipoBeneficiario = this.tipoBeneficiario;
        
        this.beneficiarioCondicionService.createBeneficiarioCondicion(this.beneficiarioCondicion)
        .subscribe((response) => {
          this.close();
          this.getBeneficiario();
  
          swal.fire({
            title: 'Nuevo Registro',
            html:
            `<b>${this.beneficiario.nombres}</b> : ${response.mensaje}`,
            icon: 'success',
            confirmButtonColor: '#3085d6',
            confirmButtonText: 'Si'
          })
          .then((result) => {
            if (result.value) {
              this.estadoBoton = true;
            }
          });
        });        
      });
    } */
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

  validarCamposTipoDocumento(tipoDocumento) {
   /* if (tipoDocumento.tipoDocumento == 'CEDULA DE IDENTIDAD' || tipoDocumento.tipoDocumento == 'CEDULA DE IDENTIDAD CODIGO DE BARRAS'
      || tipoDocumento.tipoDocumento == 'CEDULA DE IDENTIDAD CODIGO QR') {
      if(this.beneficiario.nroDocumento.indexOf("e-") != -1 
        || this.beneficiario.nroDocumento.indexOf("E-") != -1){
        this.beneficiario.tipoDocumento = this.tipoDocumentos.filter(tipo => tipo.tipoDocumento == 'CEDULA DE IDENTIDAD')[0];
        this.beneficiario.extension = "";
        this.mostrarComplemento = false;
        this.mostrarExtension = false;
      }
      else {
        this.mostrarComplemento = true;
        if(this.beneficiario.tipoDocumento != null){
          if(this.beneficiario.tipoDocumento.tipoDocumento != 'CEDULA DE IDENTIDAD CODIGO QR'){
            this.mostrarExtension = true;
          }
          else{
            this.mostrarExtension = false;
            this.beneficiario.extension = "QR";
          }
        }
        else{
          this.beneficiario.extension = "";
          this.mostrarExtension = false;
          this.beneficiario.extension = null;
        }
      }
    } else {
      this.mostrarComplemento = false;
      this.mostrarExtension = false;
      this.beneficiario.extension = "";
    }*/
  }

  calculoEdad(nacimiento) {
    var fechaNace = new Date(nacimiento);
    var fechaActual = new Date();
    var dias_tranascurridos = Math.floor(((fechaActual.getTime() - fechaNace.getTime()) / (1000 * 60 * 60 * 24) ));
    var anios = Math.floor(dias_tranascurridos/365);
    var meses_1 = dias_tranascurridos % 365;
    var meses = Math.floor(meses_1/30);
    
    var edadCadena = anios.toString() + ' años';
    if(anios < 18){
      this.menorDeEdadMensaje = 'BENEFICIARIA MENOR DE EDAD';
    }
    else if(anios > 35){
      this.menorDeEdadMensaje = 'BENEFICIARIA MAYOR DE EDAD';
    }
    else{
      this.menorDeEdadMensaje = '';
    }
    if(meses > 1){
      edadCadena = edadCadena + ' y ' + meses.toString() + ' meses';
    }    
    if(meses == 1){
      edadCadena = edadCadena + ' y ' + meses.toString() + ' mes';
    }
    return edadCadena;
  }

}
