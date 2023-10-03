import { Component, OnInit } from "@angular/core";
import { NgbModal, NgbModalOptions } from "@ng-bootstrap/ng-bootstrap";
import { Actividad } from "../../../../entities/brigadas/actividad";
import { Departamento } from "../../../../entities/departamento";
import { Municipio } from "../../../../entities/municipio";
import { MunicipioService } from "../../services/municipio/municipio.service";
import { DepartamentoService } from "../../services/departamento/departamento.service";
import { ActividadDTO } from "../../../../entities/brigadas/actividadDTO";
import { ActividadService } from "./actividad.service";
import swal from "sweetalert2";
import { tap } from "rxjs/operators";
import { GestionService } from "../../services/gestion/gestion.service";
import { Gestion } from "../../../../entities/bja/Gestion";
import { ParameterBrigade } from "../../../../entities/Parametros/ParameterBrigade";

@Component({
  selector: "app-actividades",
  templateUrl: "./actividades.component.html",
  styleUrls: ["./actividades.component.css"],
  styles: [
    `
      nz-select {
        width: 100%;
      }
    `,
  ],
})
export class ActividadesComponent implements OnInit {
  actividades: Actividad[];
  actividad: Actividad;
  tituloModal: string = "";
  modalOptions: NgbModalOptions;
  modalOptionsPDF: NgbModalOptions;
  modalOptionsMd: NgbModalOptions;
  urlActividadesBeneficiarios: string = "/actividadesBeneficiarios";
  agregarActividad: Boolean = false;
  meses: any = [
    { mes: "ENERO" },
    { mes: "FEBRERO" },
    { mes: "MARZO" },
    { mes: "ABRIL" },
    { mes: "MAYO" },
    { mes: "JUNIO" },
    { mes: "JULIO" },
    { mes: "AGOSTO" },
    { mes: "SEPTIEMBRE" },
    { mes: "OCTUBRE" },
    { mes: "NOVIEMBRE" },
    { mes: "DICIEMBRE" },
  ];
  departamentos: Departamento[];
  departamento: Departamento;
  municipios: Municipio[];
  tipos: any = [{ tipo: "BRIGADA" }, { tipo: "FERIA" }];
  gestion: Gestion = new Gestion();
  gestiones: Gestion[];
  parameterBrigade: ParameterBrigade = new ParameterBrigade;

  /*******Para paginador*******/
  itemsPage: number;
  currenPage: number;
  totalElements: number;
  totalPages: number;
  pagina: number = 0;

  buscarMes: string = "*";
  buscarDepartamento: string = "*";
  buscarGestion: number = 2023;
  estado: string;
  pageSize: number;
  total: number = 0;
  /*****************************/

  constructor(
    private ngModal: NgbModal,
    private municipiosServices: MunicipioService,
    private departamentoServices: DepartamentoService,
    private actividadService: ActividadService,
    private gestionService: GestionService
  ) {
    this.modalOptionsPDF = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    };
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "lg",
    };
    this.modalOptionsMd = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "md",
    };
  }

  ngOnInit() {
    this.getAllDepartamento();
    this.getAllGestion();
    // this.listarActividades();
  }

  getAllGestion() {
    this.gestionService.getAllGestion().subscribe((response) => {
      this.gestiones = response;
      if (this.gestiones.length != 0) {
        this.parameterBrigade.gestion = this.gestiones[0];
      }
    });
  }

  listarActividades() {
    console.log(this.parameterBrigade);
    this.parameterBrigade.pagina = this.pagina;
    this.actividadService
      .getAllActividad(this.parameterBrigade)
      .pipe(
        tap((response) => {
          (response.content as Actividad[]).forEach((actividad) => {});
        })
      )
      .subscribe((response) => {
        this.actividades = response.content as Actividad[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber + 1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }

  cambioPagina(event) {
    this.pagina = event - 1;
    this.listarActividades();
  }

  getAllDepartamento() {
    this.departamentoServices
      .getAllDepartamentosActivosReporte()
      .subscribe((response) => {
        this.departamentos = response;
        if (this.departamentos.length != 0) {
          this.parameterBrigade.departamento = this.departamentos[0];
        }
      });
  }

  getAllMunicipios(id: number) {
    this.municipiosServices
      .getMunicipioXDepartamento(id)
      .subscribe((response) => {
        this.municipios = response;
      });
  }

  compararDepartamento(o1: Departamento, o2: Departamento): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idDepartamento === o2.idDepartamento;
  }

  compararMunicipio(o1: Municipio, o2: Municipio): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idMunicipio === o2.idMunicipio;
  }

  close() {
    this.ngModal.dismissAll();
  }

  amActividad(modalActividad, item) {
    if (item == null || item == undefined) {
      this.actividad = new Actividad();
      this.tituloModal = "Agregar Actividad";
      this.agregarActividad = true;
    } else {
      this.actividad = item;
      this.departamento = this.actividad.municipio.provincia.departamento;
      this.getAllMunicipios(
        this.actividad.municipio.provincia.departamento.idDepartamento
      );
      this.tituloModal = "Editar Actividad";
      this.agregarActividad = false;
    }
    this.ngModal.open(modalActividad, this.modalOptions);
  }

  registrar() {
    this.actividad.gestion = this.gestion;
    console.log(this.actividad);
    this.actividadService
      .createActividad(this.actividad)
      .subscribe((response) => {
        this.ngModal.dismissAll();
        this.listarActividades();
        swal.fire(
          "Nuevo Registro",
          `<b>${response.tipo} </b> : ${response.mensaje}`,
          "success"
        );
      });
  }

  bajaActividad(modalBajaActividad, item) {
    this.ngModal.open(modalBajaActividad, this.modalOptionsMd);
  }

  getCargarReporte(mPdf, item) {
    this.ngModal.open(mPdf, this.modalOptionsPDF);
  }

  verActividad(mActividad, item) {
    this.ngModal.open(mActividad, this.modalOptions);
  }
}
