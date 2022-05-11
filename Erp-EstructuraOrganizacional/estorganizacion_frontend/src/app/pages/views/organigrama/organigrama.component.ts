import { Component, OnInit } from "@angular/core";
import { FormControl } from "@angular/forms";
import { ActivatedRoute } from "@angular/router";
import { NgbModal, NgbModalOptions } from "@ng-bootstrap/ng-bootstrap";
import { tap } from "rxjs/operators";
import Swal from "sweetalert2";
import { PaginadorService } from "../../../components/paginador/paginador.service";
import { Entidad } from "../../../entities/entidad";
import { Organigrama } from "../../../entities/organigrama";
import { EntidadService } from "../entidad/entidad.service";
import { OrganigramaService } from "./organigrama.service";

@Component({
  selector: "app-organigrama",
  templateUrl: "./organigrama.component.html",
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class OrganigramaComponent implements OnInit {
  organigramas: Organigrama[];
  organigrama: Organigrama;
  entidades: Entidad[];
  entidad: Entidad;
  titulo: String;
  total: number;
  modalOptions: NgbModalOptions;
  modalDetalle: NgbModalOptions;
  nuevo: Boolean;
  tituloPanel: String = "ORGANIGRAMA";
  estadoBoton: boolean;
  startDate = new FormControl(new Date());
  endDate = new FormControl(new Date());
  clonarBoton: boolean;
  
  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;  

  buscar:string;
  estado:string;
  pageSize:number;
  /*****************************/

  constructor(
    private organigramaService: OrganigramaService,
    private paginadorService: PaginadorService,
    private ngModal: NgbModal,
    private activateRoute: ActivatedRoute,
    private entidadService: EntidadService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
    };
    this.modalDetalle = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    };
  }

  ngOnInit() {
    this.buscar = '';
    this.getAllEntidades();
    this.getBuscarOrganigrama();
    this.estadoBoton = true;
  }

  //Funcion que optiene la lista Entidades
  getAllEntidades() {
    this.entidadService.getAllEntidad().subscribe((response) => {
      this.entidades = response;
    });
  }

  getBuscarOrganigrama() {

    this.organigramaService.getAllOrganigramaBuscador(
    this.buscar == '' ? '*' : this.buscar, 
    this.pagina)
    .pipe(
      tap((response) => {
        (response.content as Organigrama[]).forEach((organigrama) => {});
      })
    )
    .subscribe((response) => {
      this.organigramas = response.content as Organigrama[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  getOrganigramaById(organigrama) {
    this.organigramaService
      .getOrganigramaById(organigrama.idorganigrama)
      .subscribe((response) => {
        this.organigrama = response;
      });
  }

  getOrganigramaClonar(organigrama) {
    this.clonarBoton = false;
    this.organigramaService
      .getOrganigramaClonar(organigrama.idorganigrama)
      .subscribe((response) => {
        let idNuevo = response;
        Swal.fire({
          title: "Registro Copiado",
          html: `<b>${response}</b>: Se ha creado correctamente en la Base de Datos`,
          icon: "success",
          confirmButtonColor: "#3085d6",
          confirmButtonText: "Si",
        }).then((result) => {
          if (result.value) {
            this.clonarBoton = true;
            this.getBuscarOrganigrama();
          }
        });
      });
  }

  putEstado(organigrama, estado) {
    let estadoMensaje = "";
    if (estado === "APROBADO") estadoMensaje = "Aprobar";

    if (estado === "VIGENTE") estadoMensaje = "Poner en Vigencia";

    if (estado === "BORRADOR") estadoMensaje = "Desaprobar";

    Swal.fire({
      title: "Estás seguro?",
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: `Si, ${estadoMensaje}!`,
    }).then((result) => {
      if (result.value) {
        this.organigrama = organigrama;
        this.organigrama.estado = estado;
        this.update();
      }
    });
  }

  amOrganigrama(dorganigrama, amorganigrama) {
    this.ngModal.open(amorganigrama, this.modalOptions);
    if (dorganigrama !== undefined) {
      this.titulo = "Edicion del Organigrama";
      this.organigrama = dorganigrama;
      this.nuevo = false;
    } else {
      this.titulo = "Nuevo Organigrama";
      this.organigrama = new Organigrama();
      this.nuevo = true;
    }
  }

  amDetalle(dorganigrama, amorganigrama) {
    this.ngModal.open(amorganigrama, this.modalOptions);
    if (dorganigrama !== undefined) {
      this.titulo = "Edicion del Organigrama";
      this.organigrama = dorganigrama;
      this.nuevo = false;
    } else {
      this.titulo = "Nuevo Organigrama";
      this.organigrama = new Organigrama();
      this.nuevo = true;
    }
  }

  create(): void {
    if (this.estadoBoton == true) {
      this.estadoBoton = false;
      this.organigrama.estado = "BORRADOR";

      this.organigramaService
        .createOrganigrama(this.organigrama)
        .subscribe((response) => {
          this.close();
          this.getBuscarOrganigrama();
          Swal.fire({
            title: "Nuevo Registro",
            html: `<b>${response.organigrama.descripcion}</b>: Se ha creado correctamente en la Base de Datos`,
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
    this.organigramaService
      .updateOrganigrama(this.organigrama)
      .subscribe((response) => {
        this.close();
        this.getBuscarOrganigrama();
        Swal.fire(
          `Actualizacion`,
          `<b>${response.organigrama.descripcion}</b> : ${response.mensaje}`,
          "success"
        );
      });
  }

  delete(organigrama) {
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
        organigrama.estadoRegistro = false;
        this.organigramaService
          .updateOrganigrama(organigrama)
          .subscribe((response) => {
            this.getBuscarOrganigrama();
            Swal.fire("Eliminado!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  compararEntidad(o1: Entidad, o2: Entidad): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.identidad === o2.identidad;
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBuscarOrganigrama();
  };
}
