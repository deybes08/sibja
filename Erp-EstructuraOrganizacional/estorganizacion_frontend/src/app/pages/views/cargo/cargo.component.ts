import { Component, OnInit } from "@angular/core";
import { FormControl } from "@angular/forms";
import { ActivatedRoute } from "@angular/router";
import { NgbModal, NgbModalOptions } from "@ng-bootstrap/ng-bootstrap";
import { tap } from "rxjs/operators";
import Swal from "sweetalert2";
import { PaginadorService } from "../../../components/paginador/paginador.service";
import { Cargo } from "../../../entities/cargo";
import { CargoService } from "./cargo.service";

@Component({
  selector: "app-cargo",
  templateUrl: "./cargo.component.html",
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class CargoComponent implements OnInit {
  cargos: Cargo[];
  cargo: Cargo;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "CARGOS";
  estadoBoton: boolean;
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
    private cargoService: CargoService,
    private paginadorService: PaginadorService,
    private ngModal: NgbModal,
    private activateRoute: ActivatedRoute
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
    };
  }

  ngOnInit() {
    this.getBuscarCargo("descripcion", "*", "busqueda", 0, true); //Parametros para paginador
    this.estadoBoton = true;
  }

  getBuscarCargo(clave, valor, disparador, pagina, ejecutarBusqueda) {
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
      this.cargoService
        .getAllCargosPage(pagina, this.parametrosBusqueda)
        .pipe(
          tap((response) => {
            (response.content as Cargo[]).forEach((cargo) => {});
          })
        )
        .subscribe((response) => {
          this.cargos = response.content as Cargo[];
          this.total = this.cargos.length;
          this.botonActivoPaginador = pagina + 1; //Correccion para diferencia entre numeracion de paginador y numero de ruta
          this.paginas = this.paginadorService.ordenarPaginador(pagina,response.totalPages);
          this.paginas.reverse();
        });
    }
  }

  inputLongitud() {
    if (Number.isNaN(Number(this.cargo.codigo))) {
      this.validacionNumero = true;
    } else {
      this.validacionNumero = false;
    }
  }

  amCargo(dcargo, amcargo) {
    this.ngModal.open(amcargo, this.modalOptions);
    if (dcargo !== undefined) {
      this.titulo = "Edicion de Cargo";
      this.cargo = dcargo;
      this.nuevo = false;
    } else {
      this.titulo = "Nuevo Cargo";
      this.cargo = new Cargo();
      this.nuevo = true;
    }
  }

  create(): void {
    if (this.estadoBoton == true) {
      this.estadoBoton = false;
      this.cargo.estadoRegistro = true;
      this.cargoService.createCargo(this.cargo).subscribe((response) => {
        this.close();
        this.getBuscarCargo("descripcion", "*", "busqueda", 0, true);
        Swal.fire({
          title: "Nuevo Registro",
          html: `<b>${response.Cargo.descripcion}</b>: Se ha creado correctamente en la Base de Datos`,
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
    this.cargoService.updateCargo(this.cargo).subscribe((response) => {
      this.close();
      this.getBuscarCargo("descripcion", "*", "busqueda", 0, true);
      Swal.fire(
        `Actualizacion`,
        `<b>${response.Cargo.codigo}</b> : ${response.mensaje}`,
        "success"
      );
    });
  }

  delete(cargo) {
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
        cargo.estadoRegistro = false;
        this.cargoService.deleteCargo(cargo).subscribe((response) => {
          this.getBuscarCargo("descripcion", "*", "busqueda", 0, true);
          Swal.fire("Eliminado!", `${response.mensaje}`, "success");
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
