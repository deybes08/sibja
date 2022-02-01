import { Component, OnInit } from "@angular/core";
import { FormControl } from "@angular/forms";
import { ActivatedRoute } from "@angular/router";
import { NgbModal, NgbModalOptions } from "@ng-bootstrap/ng-bootstrap";
import { tap } from "rxjs/operators";
import Swal from "sweetalert2";
import { DireccionAdministrativa } from "../../../entities/direccionadministrativa";
import { Entidad } from "../../../entities/entidad";
import { EntidadService } from "../entidad/entidad.service";
import { DireccionAdministrativaService } from "./direccion-administrativa.service";
import { PaginadorService } from "../../../components/paginador/paginador.service";

@Component({
  selector: "app-direcciones-administrativas",
  templateUrl: "./direcciones-administrativas.component.html",
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class DireccionesAdministrativasComponent implements OnInit {
  das: DireccionAdministrativa[];
  da: DireccionAdministrativa;
  total: number;
  entidades: Entidad[];
  entidad: Entidad;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "DIRECCIONES ADMINISTRATIVAS";
  buscador: Boolean = false;
  ddireccionAdministrativa: DireccionAdministrativa;
  estadoBoton: Boolean;
  startDate = new FormControl(new Date());
  endDate = new FormControl(new Date());
  filtroNumeros: RegExp = /^[0-9]/;
  validacionNumero: boolean = false;
  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
  /****************************/

  constructor(
    private daService: DireccionAdministrativaService,
    private ngModal: NgbModal,
    private activateRoute: ActivatedRoute,
    private paginadorService: PaginadorService,
    private entidadService: EntidadService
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
  //Funcion de que Optiene la lista de Direcciones Administrativas por Entidad
  getAllDasByEntidad(entidad) {
    this.daService.getListaDaByEntidad(entidad).subscribe((response) => {
      this.das = response;
      this.total = this.das.length;
    });
  }
  //Funcion que optiene la lista de Unidades Organizacionales por Direccion Administrativa
  getBuscarDirecAdmin(clave, valor, disparador, pagina, ejecutarBusqueda) {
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
      this.daService
        .getAllDireccionAdministrativaPage(pagina, this.parametrosBusqueda)
        .pipe(
          tap((response) => {
            (response.content as DireccionAdministrativa[]).forEach(
              (direccionAdministrativa) => {}
            );
          })
        )
        .subscribe((response) => {
          this.das = response.content as DireccionAdministrativa[];
          this.total = response.totalPages;

          this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
          this.paginas = this.paginadorService.ordenarPaginador(
            pagina,
            this.total
          );
          this.paginas.reverse();
        });
    }
  }
  //Funcion que optiene la lista Entidades
  getAllEntidades() {
    this.entidadService.getAllEntidad().subscribe((response) => {
      this.entidades = response;
    });
  }
  //Funcion que optiene la lista de Direcciones Administrativas
  getAllDireccionesAdministrativas() {
    this.daService.getAllDireccionesAdministrativas().subscribe((response) => {
      this.das = response;
    });
  }

  inputLongitud() {
    if (Number.isNaN(Number(this.da.codigo))) {
      this.validacionNumero = true;
    } else {
      this.validacionNumero = false;
    }
  }

  amDireccionAdministrativa(dda, amda) {
    this.ngModal.open(amda, this.modalOptions);
    if (dda !== undefined) {
      this.titulo = "Edicion de la Direccion Administrativa";
      this.da = dda;
      this.nuevo = false;
    } else {
      this.titulo = "Nueva Direccion Administrativa";
      this.da = new DireccionAdministrativa();
      this.nuevo = true;
    }
  }

  create(entidad): void {
    if (this.estadoBoton == true) {
      this.estadoBoton = false;
      this.da.estadoRegistro = true;
      this.da.estado = 1;
      this.da.entidad = entidad;
      this.daService
        .createDireccionAdministrativa(this.da)
        .subscribe((response) => {
          this.close();          
          this.getBuscarDirecAdmin('objetoEntidad', entidad, '1Combo', 0, true);
          Swal.fire({
            title: "Nuevo Registro",
            html: `<b>${response.direccionadministrativa.descripcion}</b>: Se ha creado correctamente en la Base de Datos`,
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

  update(): void {
    this.daService
      .updateDireccionAdministrativa(this.da)
      .subscribe((response) => {
        this.close();
        
        this.getBuscarDirecAdmin('objetoEntidad', this.entidad, '1Combo', 0, true);
        Swal.fire(
          `Actualizacion`,
          `<b>${response.direccionadministrativa.codigo}</b> : ${response.mensaje}`,
          "success"
        );
      });
  }

  delete(da) {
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
        da.estadoRegistro = false;
        this.daService
          .deleteDireccionAdministrativa(da)
          .subscribe((response) => {
            this.getAllDasByEntidad(this.entidad);
            Swal.fire("Eliminado!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
