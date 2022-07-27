import { DatePipe } from "@angular/common";
import { Component, OnInit } from "@angular/core";
import { NgbModal, NgbModalOptions } from "@ng-bootstrap/ng-bootstrap";
import { PersonaBJA } from "../../../entitiesSecondary/personaBJA";
import { GestanteSuppv } from "../../../entitiesSecondary/GestanteSuppv";
import { PersonaBJAService } from "../personaBJA/personaBJA.service";
import swal from "sweetalert2";
import { BuscarBeneficiario } from "../../../parametros/BuscarBeneficiario";
import { Beneficiario } from "../../../entities/beneficiario";
import { TipoDocumentoSegip } from "../../../entities/TipoDocumentoSegip";
import { TipoDocumentoSegipService } from "../tipo-documento-segip/tipo-documento-segip.service";
import { BeneficiarioService } from "./beneficiario.service";
import { TipoDocumentoService } from "../tipo-documento/tipo-documento.service";
import { TipoDocumento } from "../../../entities/tipodocumento";
import { Genero } from "../../../entities/genero";
import { GeneroService } from "../genero/genero.service";
import { PaisService } from "../pais/pais.service";
import { Pais } from "../../../entities/Pais";
import { NgbDateStruct } from '@ng-bootstrap/ng-bootstrap';
import { formatdatepicker } from '../../../config/constantes';
import Swal from 'sweetalert2';
@Component({
  selector: "app-beneficiario",
  templateUrl: "./beneficiario.component.html",
})
export class BeneficiarioComponent implements OnInit {

  personasBja: PersonaBJA[];
  gestantesSuppv: GestanteSuppv[];
  gestanteSuppv: GestanteSuppv;
  buscarBeneficiario: BuscarBeneficiario = new BuscarBeneficiario();
  beneficiario: Beneficiario = new Beneficiario();
  tiposDocumentosSegip: TipoDocumentoSegip[];
  tipoDocumentos: TipoDocumento[];
  generos: Genero[];
  paises: Pais[];
  pais: Pais;
  beneficiarios: Beneficiario[];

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

  modalOptionsCalendario: NgbModalOptions;
  modalOptions: NgbModalOptions;
  modalOptionsTitular: NgbModalOptions;
  pipe: DatePipe;
  formatdatepicker = formatdatepicker;

  constructor(
    private ngModal: NgbModal,
    private ngModalTitular: NgbModal,
    private personaBjaService: PersonaBJAService,
    private tipoDocumentoSegipService: TipoDocumentoSegipService,
    private beneficiarioService: BeneficiarioService,
    private tipoDocumentoService: TipoDocumentoService,
    private generoService: GeneroService,
    private paisService: PaisService
  ) {
    this.modalOptionsCalendario = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "sm",
    };

    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    };

    this.modalOptionsTitular = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
    };
  }

  ngOnInit() {
    this.pipe = new DatePipe("en-US");
    this.estadoBoton = true;

    let fechaActual = new Date();
    this.fechaLimitInicio = { year: Number(fechaActual.getFullYear()) - 100, month: 1, day: 1 };
    this.fechaLimitFin = { year: Number(fechaActual.getFullYear()) - 10, month: 12, day: 31 };

    this.gestantesSuppv = [
      {
        id: 1,
        documentoIdentidad: "8643549",
        primerNombre: "Gabriela",
        segundoNombre: "Karen",
        tercerNombre: "",
        primerApellido: "Gutierrez",
        segundoApellido: "Alfaro",
        tercerApellido: "",
        fechaNacimiento: "2012-04-21",
        complemento: "1M",
        expedido: "PT",
        defuncion: false,
        email: "gabriela@bja.gob.bo",
        celular: "72359982",
        idCorresponsabilidadMadre: 50,
        numeroEmbarazo: "2",
        fechaInscripcion: "2022-01-22",
        fechaUltimaMenstruacion: "2022-01-15",
        ultimoControl: "control",
        fechaUltimoControl: "2022-01-16",
        tipo: "GESTANTE",
      },
    ];

    this.getAllTipoDocumentos();
    this.getAllGenero();
    this.getAllPais();
    this.gestanteSuppv = this.gestantesSuppv[0];
    console.log('Gestante:', this.gestanteSuppv);
  }

  getBuscarBeneficiario() {
    let documento;

    if (
      this.buscarBeneficiario.nroDocumento != "" &&
      this.buscarBeneficiario.fechaNacimiento != ""
    ) {
      console.log("Parametros:", this.buscarBeneficiario);

      this.personaBjaService
        .getBuscarPersonaPorParametros(this.buscarBeneficiario)
        .subscribe((response) => {

          if(response.repetido == "si"){
            this.estadoBoton = false;
            swal.fire('Alerta', response.mensaje, 'warning');
          } else {
            this.estadoBoton = true;
          }

          this.personasBja = response.personaBja;
          this.total = this.personasBja.length;
        });
    } else {
      swal.fire(
        "Alerta!!",
        `<b>Los campos</b> : Número de documento y Fecha de nacimiento no deben estar vacios`,
        "warning"
      );
    }
  }

  asignarTitularModal(addTitular, beneficiario) {
    this.gestanteSuppv = beneficiario;
    this.ngModal.open(addTitular, this.modalOptionsTitular);
  }

  asignarTitular() {
    this.close();
    swal.fire('Asigando!', `correctamente`, 'success')
  }

  buscarTitular(amTitular) {
    this.close();
    this.ngModal.open(amTitular, this.modalOptions);
  }

  verificarGestante(gestante, verificar) {
    this.asignarValor();
    this.ngModal.open(verificar, this.modalOptions);
    this.tituloModal = "Verificar Datos de Gestante";
    this.gestanteSuppv = gestante;
    this.nuevo = false;
  }

  asignarValor() {
    this.beneficiario.celular = Number(this.gestanteSuppv.celular);
    this.beneficiario.complemento = this.gestanteSuppv.complemento;
    this.beneficiario.defuncion = this.gestanteSuppv.defuncion;
    this.beneficiario.nroDocumento = this.gestanteSuppv.documentoIdentidad;
    this.beneficiario.correoElectronico = this.gestanteSuppv.email;
    this.beneficiario.extension = this.gestanteSuppv.expedido;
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
    this.beneficiario.tipo = this.gestanteSuppv.tipo;
    this.beneficiario.idAnterior = this.gestanteSuppv.id;
  }

  createBeneficiario(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;

      this.beneficiarioService.createBeneficiario(this.beneficiario)
      .subscribe((response) => {
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.beneficiario.nombres}</b> : ${response.mensaje}`,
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
    }
  }

  getBeneficiario() {
    this.beneficiarioService.getBeneficiario(this.buscarBeneficiario).subscribe((response) => {
      this.beneficiarios = response;
      console.log('Beneficiario:', this.beneficiarios);
      this.compararObjetos();
    });
  }

  compararObjetos() {

    let beneficiarioComparar = { 
      "celular": "",
      "nroDocumento": "",
      "defuncion": false,
      "correo": "",
      "expedido": "",
      "fechaNacimiento": "",
      "apellidos": "",
      "nombres": ""
    };

    let gestanteComparar = { 
      "celular": "",
      "nroDocumento": "",
      "defuncion": false,
      "correo": "",
      "expedido": "",
      "fechaNacimiento": "",
      "apellidos": "",
      "nombres": ""
    };

    beneficiarioComparar.celular = String(this.beneficiarios[0].celular);
    beneficiarioComparar.nroDocumento = this.beneficiarios[0].nroDocumento + this.beneficiarios[0].complemento;
    beneficiarioComparar.defuncion = this.beneficiarios[0].defuncion;
    beneficiarioComparar.correo = this.beneficiarios[0].correoElectronico;
    beneficiarioComparar.expedido = this.beneficiarios[0].extension;
    beneficiarioComparar.fechaNacimiento = String(this.beneficiarios[0].fechaNacimiento);
    beneficiarioComparar.apellidos = this.beneficiarios[0].primerApellido + this.beneficiarios[0].segundoApellido;
    beneficiarioComparar.nombres = this.beneficiarios[0].nombres.replace(/ /g, "");

    gestanteComparar.celular = this.gestantesSuppv[0].celular;
    gestanteComparar.nroDocumento = this.gestantesSuppv[0].documentoIdentidad + this.gestantesSuppv[0].complemento;
    gestanteComparar.defuncion = this.gestantesSuppv[0].defuncion;
    gestanteComparar.correo = this.gestantesSuppv[0].email;
    gestanteComparar.expedido = this.gestantesSuppv[0].expedido;
    gestanteComparar.fechaNacimiento = String(this.gestantesSuppv[0].fechaNacimiento);
    gestanteComparar.apellidos = this.gestantesSuppv[0].primerApellido + this.gestantesSuppv[0].segundoApellido + this.gestantesSuppv[0].tercerApellido;
    gestanteComparar.nombres = this.gestantesSuppv[0].primerNombre + this.gestantesSuppv[0].segundoNombre + this.gestantesSuppv[0].tercerNombre;
    
    console.log('BeneficiarioComparar:', beneficiarioComparar);

    console.log('GestanteComparar:', gestanteComparar);


    if(JSON.stringify(beneficiarioComparar) === JSON.stringify(gestanteComparar)) {
      console.log('coinciden');
    } else {
      console.log('no coinciden');
    }
  }

  getAllTipoDocumentoSegips() {
    this.tipoDocumentoSegipService.getAllTipoDocumentoSegip().subscribe((response) => {
      this.tiposDocumentosSegip = response;
    });
  }

  getAllTipoDocumentos() {
    this.tipoDocumentoService.getAllTipoDocumentos().subscribe((response) => {
      this.tipoDocumentos = response;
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

  calendarioModal(calendario) {
    this.ngModal.open(calendario, this.modalOptionsCalendario);
  }

  calendarioModalTitular(calendarioTitular) {
    this.ngModalTitular.open(calendarioTitular, this.modalOptionsCalendario);
  }

  cambioFecha(date) {
    this.buscarBeneficiario.fechaNacimiento = this.pipe.transform(
      date,
      "yyyy-MM-dd"
    );
    this.ngModal.dismissAll();
  }

  cambioFechaTitular(date) {
    this.buscarBeneficiario.fechaNacimiento = this.pipe.transform(
      date,
      "yyyy-MM-dd"
    );
    this.ngModalTitular.dismissAll;
  }

  closeCalendario() {
    this.fechaNacimiento = null;
    this.ngModal.dismissAll();
  }

  close() {
    this.ngModal.dismissAll();
  }

  closeTitular() {
    this.ngModalTitular.dismissAll();
  }

}
