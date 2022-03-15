import { Component, OnInit } from "@angular/core";
import { NgbModal, NgbModalOptions } from "@ng-bootstrap/ng-bootstrap";
import { tap } from "rxjs/operators";
import { PaginadorService } from "../../../components/paginador/paginador.service";
import { CentroSalud } from "../../../entities/centro-salud";
import { Departamento } from "../../../entities/deparatmento";
import { Municipio } from "../../../entities/municipio";
import { Provincia } from "../../../entities/provincia";
import { RedSalud } from "../../../entities/red-salud";
import { CentroSaludService } from "../centro-salud/centro-salud.service";
import { DepartamentoService } from "../departamento/departamento.service";
import { MunicipioService } from "../municipio/municipio.service";
import { ProvinciaService } from "../provincia/provincia.service";
import { RedSaludService } from "../red-salud/red-salud.service";

@Component({
  selector: "app-asignacion-redsalud-centrosalud",
  templateUrl: "./asignacion-redsalud-centrosalud.component.html",
  styleUrls: ["../../../components/paginador/paginador.component.css"]
})
export class AsignacionRedsaludCentrosaludComponent implements OnInit {

  tituloPanel: string = "CENTROS DE SALUD POR RED DE SALUD";
  verCmdRedSalud: boolean;
  verTxtBuscar: boolean;
  total: number;
  titulo: string;

  departamentos: Departamento[];
  departamento: Departamento;
  provincias: Provincia[];
  provincia: Provincia;
  municipios: Municipio[];
  municipio: Municipio;
  redesSalud: RedSalud[];
  redSalud: RedSalud;
  centrosSalud: CentroSalud[];

  modalOptionsAsignacion:NgbModalOptions;

    /*******Para paginador*******/
    buscar: any;
    paginas: number[];
    botonActivoPaginador: number = 0;
    parametrosBusqueda: object = {};
    /****************************/

  constructor(
    private departamentoService: DepartamentoService,
    private ngModal: NgbModal,
    private paginadorService: PaginadorService,
    private redSaludService: RedSaludService,
    private centroSaludService: CentroSaludService,
    private provinciaService: ProvinciaService,
    private municipioService: MunicipioService
  ) {
    this.modalOptionsAsignacion = {
      size: "lg",
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
    };
  }

  ngOnInit() {
    this.verTxtBuscar = false;
    this.verCmdRedSalud = false;
    this.getAllDepartamentosActivos();
  }

  getAllDepartamentosActivos() {
    this.departamentoService
      .getAllDepartamentosActivos()
      .subscribe((response) => {
        this.departamentos = response;
      });
  }

  getAllCentrosSaludByDepartamentoAndActivos(departamento) {
    this.redSaludService
      .getAllRedesSaludActivosByDepartamento(departamento)
      .subscribe((response) => {
        this.redesSalud = response;

        this.centrosSalud = [];
        this.verTxtBuscar = false;

        if( this.redesSalud.length > 0 ) {
          this.verCmdRedSalud = true;
        } else {
          this.verCmdRedSalud = false;
        }
      });
  }

  getBuscarCentroSalud(clave, valor, disparador, pagina, ejecutarBusqueda) {

    this.verTxtBuscar = true;

    /*******************************************/
    if(disparador == "paginador"){
      if (this.buscar == null || this.buscar === '' || this.buscar === undefined) {
        valor = '*';
      }else{
        valor = this.buscar;
      }
    }else{
      if (valor == null || valor === '' || valor === undefined) {
        valor = '*';
      }
    }

    if(disparador != "disparador"){
      this.parametrosBusqueda[clave] = valor;
    }
    /*******************************************/
    if(ejecutarBusqueda == true){
      //console.log(Object.keys(this.parametrosBusqueda).length);
      this.centroSaludService.getCentrosSaludAsignadosRedSalud(pagina, this.parametrosBusqueda)
      .pipe(
        tap(response => {
          (response.content as CentroSalud[]).forEach(centroSalud => {});
        })
      ).subscribe(response => {
        this.centrosSalud = response.content as CentroSalud[];
        this.total = response.totalPages;
        
        this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
        this.paginas = new Array();
        this.paginas = this.paginadorService.ordenarPaginador(pagina, this.total);
      });
    }
  }

  openModalAsignacion(modal) {

    this.municipios = [];

    this.ngModal.open(modal, this.modalOptionsAsignacion);
    this.titulo = `Administración de Centros de Salud de la Red de Salud: ${this.redSalud.nombreRedSalud}`;

    this.getAllProvinciasByDepartamentoActivos(this.departamento);
  }

  getAllProvinciasByDepartamentoActivos(departamento) {
    this.provinciaService.getAllProvinciasActivos(departamento)
    .subscribe((response) => {
      this.provincias = response;
    });
  }

  getAllMunicipiosByProvinciaActivos(provincia) {
    this.municipioService.getAllMunicipiosActivos(provincia)
    .subscribe((response) => {
      this.municipios = response;
    });
  }

  close() {
    this.ngModal.dismissAll();
  }
}
