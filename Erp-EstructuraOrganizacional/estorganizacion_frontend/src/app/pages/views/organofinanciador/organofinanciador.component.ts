import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { OrganoFinanciador } from '../../../entities/organofinanciador';
import { OrganofinanciadorService } from './organofinanciador.service';
import Swal from "sweetalert2";
import { tap } from 'rxjs/operators';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { FuentefinanciamientoService } from '../fuentefinanciamiento/fuentefinanciamiento.service';
import { FuenteFinanciamiento } from '../../../entities/fuentefinanciamiento';

@Component({
  selector: 'app-organofinanciador',
  templateUrl: './organofinanciador.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class OrganofinanciadorComponent implements OnInit {

  organoFinanciadores: OrganoFinanciador[];
  organoFinanciador: OrganoFinanciador;
  fuenteFinanciamientos: FuenteFinanciamiento[];
  fuenteFinanciamiento: FuenteFinanciamiento = new FuenteFinanciamiento();
  fuenteF:FuenteFinanciamiento;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "ORGANOS FINANCIADORES";
  estadoBoton: boolean;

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

  constructor(private organoFinanciadorService: OrganofinanciadorService, private ngModal: NgbModal,
    private paginadorService: PaginadorService, private fuenteFinanciamientoService: FuentefinanciamientoService) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
    };
  }

  ngOnInit() {
    this.getAllFuenteFinanciamientoVigentes();
    this.estadoBoton = true;
  }

  amOrganoFinanciador(organoFinanciador, fuenteFinanciamiento, am) {
    this.fuenteFinanciamiento = fuenteFinanciamiento;
    this.ngModal.open(am, this.modalOptions);
    if (organoFinanciador !== undefined) {
      this.titulo = "Edicion de organo financiador";
      this.organoFinanciador = organoFinanciador;
      this.nuevo = false;
    } else {
      this.titulo = "Nuevo organo financiador";
      this.organoFinanciador = new OrganoFinanciador();
      this.nuevo = true;
    }
  }

  create(): void {
    if (this.estadoBoton == true) {
      this.estadoBoton = false;
      this.organoFinanciador.fuenteFinanciamiento = this.fuenteFinanciamiento;
      this.organoFinanciadorService.createOrganoFinanciador(this.organoFinanciador).subscribe((response) => {
        console.log(response);
        this.close();
        this.getBuscarOrganoFinanciador();
        Swal.fire({
          title: "Nuevo Registro",
          html: `<b>${response.organoFinanciador.descripcion}</b>: Se ha creado correctamente en la Base de Datos`,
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
    this.organoFinanciadorService.updateOrganoFinanciador(this.organoFinanciador).subscribe((response) => {
      this.close();
      Swal.fire(
        `Actualizacion`,
        `<b>${response.organoFinanciador.descripcion}</b> : ${response.mensaje}`,
        "success"
      );
    });
  }

  getBuscarOrganoFinanciador() {

    this.organoFinanciadorService.getBuscarOrganoFinanciador(
    this.fuenteF.idFuenteFinanciamiento, 
    this.pagina)
    .pipe(
      tap((response) => {
        (response.content as OrganoFinanciador[]).forEach((cargo) => {});
      })
    )
    .subscribe((response) => {
      this.organoFinanciadores = response.content as OrganoFinanciador[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  getAllFuenteFinanciamientoVigentes() {
    this.fuenteFinanciamientoService.getAllFuenteFinanciamientoVigentes()
    .subscribe((response) => {
      this.fuenteFinanciamientos = response;
      this.total = this.fuenteFinanciamientos.length;
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBuscarOrganoFinanciador();
  };
}
