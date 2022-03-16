import { Component, OnInit } from "@angular/core";
import { NgbModal, NgbModalOptions } from "@ng-bootstrap/ng-bootstrap";
import { tap } from "rxjs/operators";
import { PaginadorService } from "../../../components/paginador/paginador.service";
import { AsignacionRedSaludCentroSalud } from "../../../entities/AsignacionRedSaludCentroSalud";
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
import { AsignacionRedsaludCentrosaludService } from "./asignacion-redsalud-centrosalud.service";
import swal from 'sweetalert2';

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
  estadoBoton: boolean;

  departamentos: Departamento[];
  departamento: Departamento;
  provincias: Provincia[];
  provincia: Provincia;
  municipios: Municipio[];
  municipio: Municipio;
  redesSalud: RedSalud[];
  redSalud: RedSalud;
  centrosSalud: CentroSalud[];
  centrosSaludDisponible: CentroSalud[];
  asignacionesRedSaludCentroSalud: AsignacionRedSaludCentroSalud[];
  asignacionRedsaludCentrosalud: AsignacionRedSaludCentroSalud;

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
    private municipioService: MunicipioService,
    private asignacionRedsaludCentrosaludService: AsignacionRedsaludCentrosaludService
  ) {
    this.modalOptionsAsignacion = {
      size: "lg",
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
    };
  }

  ngOnInit() {
    this.estadoBoton = true;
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
    this.redesSalud = [];
    this.municipios = [];
    this.provincias = [];
    this.asignacionesRedSaludCentroSalud = [];
    this.centrosSaludDisponible = [];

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
    this.asignacionesRedSaludCentroSalud = [];
    this.centrosSaludDisponible = [];
    this.municipios = [];

    if( this.provincia != undefined)
      this.getAllMunicipiosByProvinciaActivos(this.provincia);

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
    this.ngModal.open(modal, this.modalOptionsAsignacion);
    this.titulo = `(Departamento de: ${this.departamento.descripcion}) - (Red de Salud: ${this.redSalud.nombreRedSalud})`;

    this.getAllProvinciasByDepartamentoActivos(this.departamento);
  }

  getAllProvinciasByDepartamentoActivos(departamento) {
    this.provinciaService.getAllProvinciasActivos(departamento)
    .subscribe((response) => {
      this.provincias = response;
    });
  }

  getAllMunicipiosByProvinciaActivos(provincia) {
    this.municipios = [];
    this.centrosSaludDisponible = [];

    this.municipioService.getAllMunicipiosActivos(provincia)
    .subscribe((response) => {
      this.municipios = response;
    });
  }

  getAllCentroSalusAsignadosPorRedSalud() {
    this.asignacionRedsaludCentrosaludService.getAllCentroSaludAsignadosPorRedSalud(this.redSalud)
    .subscribe((response) => {
      this.asignacionesRedSaludCentroSalud = response;
    });
  }

  getAllCentroSaludDisponible(municipio) {
    this.centroSaludService.getAllCentroSaludDisponiblesPorMunicipio(municipio)
    .subscribe((response) => {
      this.centrosSaludDisponible = response;
    });
  }

  asignarCentroSaludRedSalud(centroSalud) {

    this.asignacionRedsaludCentrosaludService.getAsignacionSiExiste(centroSalud, this.redSalud)
    .subscribe((response) => {

      if( response !== null) {
        this.asignacionRedsaludCentrosalud = response;
        this.asignacionRedsaludCentrosalud.estado = true;

        this.updated();
      } else {
        this.asignacionRedsaludCentrosalud = new AsignacionRedSaludCentroSalud();
        this.asignacionRedsaludCentrosalud.estado = true;
        this.asignacionRedsaludCentrosalud.centroSalud = centroSalud;
        this.asignacionRedsaludCentrosalud.redSalud = this.redSalud;

        this.create();
      }
    });
  }

  darBajaAsignacion(asignacion) {
    this.asignacionRedsaludCentrosalud = asignacion;
    this.asignacionRedsaludCentrosalud.estado = false;

    this.updated();
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.asignacionRedsaludCentrosaludService.createAsignacionCentroSaludRedSalud(this.asignacionRedsaludCentrosalud)
      .subscribe((response) => {
        this.getAllCentroSalusAsignadosPorRedSalud();
        this.getAllCentroSaludDisponible(this.municipio);
        this.getBuscarCentroSalud('idRedSalud', this.redSalud.idRedSalud, 'buscador', 0,  true);
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.asignacionRedsaludCentrosalud.centroSalud.nombreCentroSalud}</b> : ${response.mensaje}`,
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

  updated(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.asignacionRedsaludCentrosaludService.updateAsignacionCentroSaludRedSalud(this.asignacionRedsaludCentrosalud)
      .subscribe((response) => {
        this.getAllCentroSalusAsignadosPorRedSalud();
        this.getAllCentroSaludDisponible(this.municipio);
        this.getBuscarCentroSalud('idRedSalud', this.redSalud.idRedSalud, 'buscador', 0,  true);
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.asignacionRedsaludCentrosalud.centroSalud.nombreCentroSalud}</b> : ${response.mensaje}`,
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

  close() {
    this.ngModal.dismissAll();
  }
}
