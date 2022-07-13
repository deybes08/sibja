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

  tituloPanel: string = "BENEFICIARIOS";
  nroDocumento: string = "";
  complemento: string = "";
  total: number = 0;
  fechaNacimiento: string = "";
  tituloModal: string;
  nuevo: boolean;

  modalOptionsCalendario: NgbModalOptions;
  modalOptions: NgbModalOptions;
  pipe: DatePipe;

  constructor(
    private ngModal: NgbModal,
    private personaBjaService: PersonaBJAService,
    private tipoDocumentoSegipService: TipoDocumentoSegipService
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
  }

  ngOnInit() {
    this.pipe = new DatePipe("en-US");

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

    this.getAllTipoDocumentoSegips();
    this.gestanteSuppv = this.gestantesSuppv[0];
    console.log('Gestante:', this.gestanteSuppv);
  }

  getBuscarBeneficiario() {
    let documento;

    if (
      this.buscarBeneficiario.nroDocumento != "" &&
      this.buscarBeneficiario.fechaNacimiento != ""
    ) {
      if (this.buscarBeneficiario.complemento != "") {
        documento =
          this.buscarBeneficiario.nroDocumento +
          "-" +
          this.buscarBeneficiario.complemento;
      }
      console.log("Parametros:", this.buscarBeneficiario);

      this.personaBjaService
        .getBuscarPersonaBja(this.buscarBeneficiario)
        .subscribe((response) => {
          this.personasBja = response;
          console.log("Personas:", this.personasBja);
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

  getAllTipoDocumentoSegips() {
    this.tipoDocumentoSegipService.getAllTipoDocumentoSegip().subscribe((response) => {
      this.tiposDocumentosSegip = response;
    });
  }

  compararTipoDocumento(o1: TipoDocumentoSegip, o2: TipoDocumentoSegip): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  calendarioModal(calendario) {
    this.ngModal.open(calendario, this.modalOptionsCalendario);
  }

  cambioFecha(date) {
    this.buscarBeneficiario.fechaNacimiento = this.pipe.transform(
      date,
      "yyyy-MM-dd"
    );
    this.ngModal.dismissAll();
  }

  closeCalendario() {
    this.fechaNacimiento = null;
    this.ngModal.dismissAll();
  }

  close() {
    this.ngModal.dismissAll();
  }
}
