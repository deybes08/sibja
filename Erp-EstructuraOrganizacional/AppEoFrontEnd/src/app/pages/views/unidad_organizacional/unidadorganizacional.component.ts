import { Component, OnInit } from "@angular/core";
import { ActivatedRoute } from "@angular/router";
import { NgbModal, NgbModalOptions } from "@ng-bootstrap/ng-bootstrap";
import { tap } from "rxjs/operators";
import Swal from "sweetalert2";
import { DireccionAdministrativa } from "../../../entities/direccionadministrativa";
import { Entidad } from "../../../entities/entidad";
import { UnidadOrganizacional } from "../../../entities/unidadorganizacional";
import { DireccionAdministrativaService } from "../direcciones_administrativas/direccion-administrativa.service";
import { EntidadService } from "../entidad/entidad.service";
import { UnidadOrganizacionalService } from "./unidadorganizacional.service";
import { PaginadorService } from "../../../components/paginador/paginador.service";
import { FormControl } from "@angular/forms";

@Component({
  selector: "app-unidadorganizacional",
  templateUrl: "./unidadorganizacional.component.html",
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class UnidadorganizacionalComponent implements OnInit {
  unidadesOrganizacionales: UnidadOrganizacional[];
  unidadOrganizacional: UnidadOrganizacional;
  entidades: Entidad[];
  direccionesAdministrativas: DireccionAdministrativa[];
  direccionAdministrativa: DireccionAdministrativa;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "UNIDADES ORGANIZACIONALES";
  denominacion: string;
  ddireccionesAdministrativas: String;
  entidadpru: string;
  mostrarBotonNuevo: boolean = false;
  dunidadOrganizacional: UnidadOrganizacional;
  estadoBoton: Boolean;
  startDate = new FormControl(new Date());
  endDate = new FormControl(new Date());
  mostrarBusqueda: Boolean = false;
  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
  /****************************/

  constructor(
    private ngModal: NgbModal,
    private daService: DireccionAdministrativaService,
    private entidadService: EntidadService,
    private uoService: UnidadOrganizacionalService,
    private activateRoute: ActivatedRoute,
    private paginadorService: PaginadorService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
    };
  }

  ngOnInit() {
    this.getAllEntidades();
    this.estadoBoton = true;
  }

  getBuscarUnidadOrganizacional(clave,valor,disparador,pagina,ejecutarBusqueda) {
    if (disparador == "paginador") {
      if (
        this.buscar == null ||
        this.buscar === "" ||
        this.buscar === undefined
      ) {
        valor = "*";
      } else {
        valor = this.buscar;
      }
    } else {
      if (valor == null || valor === "" || valor === undefined) {
        valor = "*";
      }
    }

    if (disparador != "disparador") {
      this.parametrosBusqueda[clave] = valor;
    }

    if (ejecutarBusqueda == true) {
      this.denominacion = this.parametrosBusqueda[
        "objetoDireccionesAdministrativas"
      ].descripcion;      
      this.uoService
        .getAllUnidadOrganizacionalPage(pagina, this.parametrosBusqueda)
        .pipe(
          tap((response) => {
            (response.content as UnidadOrganizacional[]).forEach(
              (unidadOrganizacional) => {}
            );
          })
        )
        .subscribe((response) => {
          this.unidadesOrganizacionales = response.content as UnidadOrganizacional[];
          this.total = this.unidadesOrganizacionales.length;
          if(this.total > 0){
            this.mostrarBusqueda = true;
          };
          this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
          this.paginas = this.paginadorService.ordenarPaginador(pagina,response.totalPages);
          this.paginas.reverse();
          this.mostrarBotonNuevo = true;
        });
    }
  }

  //Funcion que optiene la lista de Entidades
  getAllEntidades() {
    this.entidadService.getAllEntidad().subscribe((response) => {
      this.entidades = response;
    });
  }
  //Funcion que optiene la lista de Direcciones Administrativas por Entidad
  getAllDasByEntidad(entidad) {
    this.paginas = [];
    this.direccionesAdministrativas = null;
    this.daService.getListaDaByEntidad(entidad).subscribe((response) => {
      this.direccionesAdministrativas = response;
      this.total = this.direccionesAdministrativas.length;
      if (this.total == 0) {
        this.mostrarBotonNuevo = false;
        this.unidadesOrganizacionales = null;
      }
      this.unidadesOrganizacionales = null;      
    });
  }
  //Funcion que optiene la lista de Unidades Organizacionales
  getAllUnidadesOrganizacionales() {
    this.uoService.getAllUnidadOrganizacional().subscribe((response) => {
      this.unidadesOrganizacionales = response;
    });
  }
  //Funcion que optiene la lista de Unidades Organizacionales por Direccion Administrativa
  getAllUnidadOrganizacionalByDa(direcAdministrativa) {
    this.denominacion = direcAdministrativa.descripcion;
    this.uoService
      .getAllUnidadOrganizacionalByDa(direcAdministrativa.idda)
      .subscribe((response) => {
        this.unidadesOrganizacionales = response;
        this.total = this.unidadesOrganizacionales.length;
      });
  }

  amUnidadOrganizacional(dUnidadOrganizacional, amunidadorganizacional) {
    this.ngModal.open(amunidadorganizacional, this.modalOptions);
    if (dUnidadOrganizacional !== undefined) {
      this.titulo = "Edicion de Unidad Organizacional";
      this.unidadOrganizacional = dUnidadOrganizacional;
      this.nuevo = false;
    } else {
      this.titulo = "Nueva Unidad Organizacional";
      this.unidadOrganizacional = new UnidadOrganizacional();
      this.nuevo = true;
    }
  }
  //Funcion para crear un registro nuevo
  create(direccionAdministrativa): void {
    if (this.estadoBoton == true) {
      this.estadoBoton = false;
      this.unidadOrganizacional.estadoRegistro = true;
      this.unidadOrganizacional.estado = 1;
      this.unidadOrganizacional.direccionAdministrativa = direccionAdministrativa;
      this.uoService
        .createUnidadOrganizacional(this.unidadOrganizacional)
        .subscribe((response) => {
          this.close();          
          this.getBuscarUnidadOrganizacional(
            "objetoDireccionesAdministrativas",
            direccionAdministrativa,
            "2ndcombo",
            0,
            true
          );
          Swal.fire({
            title: "Nuevo Registro",
            html: `<b>${response.unidadOrganizacional.descripcion}</b>: Se ha creado correctamente en la Base de Datos`,
            icon: "success",
            confirmButtonColor: "#3085d6",
            confirmButtonText: "Si",
          }).then((result) => {
            if (result.value) {
              this.estadoBoton = true;
            }
          });
        });
    }
  }
  //Funcion para Actualizar un registro
  update(): void {    
    this.uoService
      .updateUnidadOrganizacional(this.unidadOrganizacional)
      .subscribe((response) => {
        this.ngModal.dismissAll();        
        this.getBuscarUnidadOrganizacional(
          "objetoDireccionesAdministrativas",
          this.unidadOrganizacional.direccionAdministrativa,
          "2ndcombo",
          0,
          true
        );
        Swal.fire(
          `Actualizacion`,
          `<b>${response.unidadOrganizacional.descripcion}</b> : ${response.mensaje}`,
          "success"
        );
      });
  }
  //Funcion de Borrado Logico de un registro
  delete(unidadOrganizacional) {
    Swal.fire({
      title: "Estás seguro?",
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, elimínalo!",
    }).then((result) => {
      if (result.value) {
        unidadOrganizacional.estadoRegistro = false;
        this.uoService
          .updateUnidadOrganizacional(unidadOrganizacional)
          .subscribe((response) => {
            this.getAllUnidadOrganizacionalByDa(
              unidadOrganizacional.direccionAdministrativa
            );
            Swal.fire("Eliminado!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
