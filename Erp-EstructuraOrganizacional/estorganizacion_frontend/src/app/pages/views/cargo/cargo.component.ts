import { Component, OnInit } from "@angular/core";
import { FormControl } from "@angular/forms";
import { ActivatedRoute } from "@angular/router";
import { NgbModal, NgbModalOptions } from "@ng-bootstrap/ng-bootstrap";
import {catchError, tap} from 'rxjs/operators';
import Swal from "sweetalert2";
import { PaginadorService } from "../../../components/paginador/paginador.service";
import { Cargo } from "../../../entities/cargo";
import { CargoService } from "./cargo.service";
import {ParametrosReporteOrgGral} from '../../../parametros/ParametrosReporteOrgGral';
import swal from 'sweetalert2';
import {throwError} from 'rxjs';
import {ParametrosReporteCargos} from '../../../parametros/ParametrosReporteCargos';
import {LoginService} from '../login/login.service';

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
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;

  buscar:string;
  estado:string;
  pageSize:number;
  /*****************************/

  modalOptionsReporte: NgbModalOptions;
  cargando: boolean;
  reporteUrl: string;
  nombreReporte: string;
  parametrosReporte: ParametrosReporteCargos;

  constructor(
    private cargoService: CargoService,
    private paginadorService: PaginadorService,
    private ngModal: NgbModal,
    private activateRoute: ActivatedRoute,
    private _loginService: LoginService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
    };

    this.modalOptionsReporte = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      centered: true,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.buscar = '';
    this.getBuscarCargo(); //Parametros para paginador
    this.estadoBoton = true;
    this.parametrosReporte = new ParametrosReporteCargos();
  }

  getBuscarCargo() {

    this.cargoService.getAllCargosPage(
    this.buscar == '' ? '*' : this.buscar,
    this.pagina)
    .pipe(
      tap((response) => {
        (response.content as Cargo[]).forEach((cargo) => {});
      })
    )
    .subscribe((response) => {
      this.cargos = response.content as Cargo[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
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
        this.getBuscarCargo();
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
      this.getBuscarCargo();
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
          this.getBuscarCargo();
          Swal.fire("Eliminado!", `${response.mensaje}`, "success");
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getBuscarCargo();
  };

  //// METODOS REPORTE ////
  openModalReporte(tipo: string, reporteCargos) {
    this.cargando = true;
    if (tipo === 'pdf') {
      this.ngModal.open(reporteCargos, this.modalOptionsReporte);
    }
    this.getCargarReporte(tipo);
  }

  getCargarReporte(tipo: string) {
    this.parametrosReporte.tipo = tipo;
    this.parametrosReporte.usuario = this._loginService.usuario.usuario;
    this.cargoService.getReporteCargos(this.parametrosReporte).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        return throwError(e);
      })
    ).subscribe(data => {
      this.cargando = false;
      const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.visualizarReporte();
    });
  }

  // reporte excel crudo
  getCargarReporteExcel(tipo: string) {
    this.cargando = true;
    this.parametrosReporte.tipo = tipo;
    this.cargoService.getReporteCargosExcel(this.parametrosReporte).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporte();
    });
  }

  visualizarReporte() {
    if (this.parametrosReporte.tipo === 'pdf') {

      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizador').appendChild(reporte);
    }

    if (this.parametrosReporte.tipo === 'xlsx') {
      const reporte = document.createElement('a');
      reporte.setAttribute('style', 'display:none;');
      document.body.appendChild(reporte);
      reporte.href = this.reporteUrl;
      reporte.download = this.nombreReporte + '.' + this.parametrosReporte.tipo;
      reporte.click();
    }

  }
}
