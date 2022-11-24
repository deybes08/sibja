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
import { FormControl } from "@angular/forms";
import { InfraestructuraService } from "../infraestructura/infraestructura.service";
import { Infraestructura } from "../../../entities/Infraestructura";

import {catchError} from 'rxjs/operators';
import {throwError} from 'rxjs';
import swal from 'sweetalert2';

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
  dunidadOrganizacional: UnidadOrganizacional;
  ddireccionesAdministrativas: DireccionAdministrativa;
  infraestructuras: Infraestructura[];

  total: number;
  modalOptions: NgbModalOptions;
  modalOptionsReporte: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "UNIDADES ORGANIZACIONALES";
  denominacion: string;
  entidadpru: string;
  mostrarBotonNuevo: boolean = false;
  estadoBoton: Boolean;
  startDate = new FormControl(new Date());
  endDate = new FormControl(new Date());
  
  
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

  reporteUrl:string;
  cargando: boolean;
  nombreReporte: string;

  constructor(
    private ngModal: NgbModal,
    private daService: DireccionAdministrativaService,
    private entidadService: EntidadService,
    private uoService: UnidadOrganizacionalService,
    private infraestructuraService: InfraestructuraService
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
      size: 'xl'
    };
  }

  ngOnInit() {
    this.getAllEntidades();
    this.estadoBoton = true;
    this.buscar = '';
    this.getallInfraestructuraActivos();
  }

  getBuscarUnidadOrganizacional() {

    this.denominacion = this.ddireccionesAdministrativas.descripcion;

    this.uoService.getAllUnidadOrganizacionalPage(
    this.ddireccionesAdministrativas.idda,
    this.buscar == '' ? '*' : this.buscar, 
    this.pagina)
    .pipe(
      tap((response) => {
        (response.content as UnidadOrganizacional[]).forEach(
          (unidadOrganizacional) => {}
        );
      })
    )
    .subscribe((response) => {
      this.unidadesOrganizacionales = response.content as UnidadOrganizacional[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  //Funcion que optiene la lista de Entidades
  getAllEntidades() {
    this.entidadService.getAllEntidad().subscribe((response) => {
      this.entidades = response;
    });
  }
  //Funcion que optiene la lista de Direcciones Administrativas por Entidad
  getAllDasByEntidad(entidad) {
    this.ddireccionesAdministrativas = null;
    this.direccionesAdministrativas = null;
    this.daService.getListaDaByEntidad(entidad).subscribe((response) => {
      this.direccionesAdministrativas = response;
      this.total = this.direccionesAdministrativas.length;

      this.unidadesOrganizacionales = null;      
    });
  }
  //Funcion que optiene la lista de Unidades Organizacionales
  getAllUnidadesOrganizacionales() {
    this.uoService.getAllUnidadOrganizacional().subscribe((response) => {
      this.unidadesOrganizacionales = response;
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
          this.getBuscarUnidadOrganizacional();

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
        this.getBuscarUnidadOrganizacional();
        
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
            this.getBuscarUnidadOrganizacional();
            Swal.fire("Eliminado!", `${response.mensaje}`, "success");
          });
      }
    });
  }


  getallInfraestructuraActivos() {
    this.infraestructuraService.getAllInfraestructuraActivos()
      .subscribe((response) => {
        this.infraestructuras = response;
      })
  }

  compararInfraestructura(o1: Infraestructura, o2: Infraestructura): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idInfraestructura === o2.idInfraestructura;
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBuscarUnidadOrganizacional();
  };

  getCargarReporte(ddireccionesAdministrativas, reporteModal, tipo){
    console.log(ddireccionesAdministrativas.idda);

    if (tipo === 'pdf') {
      this.ngModal.open(reporteModal, this.modalOptionsReporte);
      this.deletehijo(tipo, ddireccionesAdministrativas.idda);
    } else {
      this.getReportePersonal(tipo, ddireccionesAdministrativas.idda);
    }        
  }

  getReportePersonal(tipo, id){
    console.log(tipo);
    this.cargando = true;
    this.uoService.getReporte(tipo, id).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/'+tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporte(tipo);
    });
  }

  deletehijo(tipo, tipoPersonal) {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReportePersonal(tipo, tipoPersonal);
  }

  visualizarReporte(tipo) {   
    if (tipo == 'pdf') {

      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizador').appendChild(reporte);
    }

    if (tipo === 'xlsx') {
      const reporte = document.createElement('a');
      reporte.setAttribute('style', 'display:none;');
      document.body.appendChild(reporte);
      reporte.href = this.reporteUrl;
      reporte.download = this.nombreReporte + '.' + 'xlsx';
      reporte.click();
    }
  }

  closeReporte(): void {
    this.ngModal.dismissAll();
  }
}
