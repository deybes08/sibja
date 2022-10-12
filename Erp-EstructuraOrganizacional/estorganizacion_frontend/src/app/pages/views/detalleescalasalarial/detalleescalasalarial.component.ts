import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { catchError, tap } from 'rxjs/operators';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Categoria } from '../../../entities/categoria';
import { DetalleEscalaSalarial } from '../../../entities/detalleescalasalarial';
import { EscalaSalarial } from '../../../entities/escalasalarial';
import { FuenteFinanciamiento } from '../../../entities/fuentefinanciamiento';
import { Gestion } from '../../../entities/gestion';
import { OrganoFinanciador } from '../../../entities/organofinanciador';
import { CategoriaService } from '../categoria/categoria.service';
import { EscalasalarialService } from '../escalasalarial/escalasalarial.service';
import { FuentefinanciamientoService } from '../fuentefinanciamiento/fuentefinanciamiento.service';
import { OrganofinanciadorService } from '../organofinanciador/organofinanciador.service';
import { DestalleescalasalarialService } from './destalleescalasalarial.service';
import Swal from 'sweetalert2';
import { PuestoService } from '../puesto/puesto.service';
import { Puesto } from '../../../entities/puesto';
import { ReportesService } from '../reporte/reportes.service';
import { Parametro } from '../../../entities/parametros/parametro';
import { throwError } from 'rxjs';

@Component({
  selector: 'app-detalleescalasalarial',
  templateUrl: './detalleescalasalarial.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class DetalleescalasalarialComponent implements OnInit {

  gestiones: Gestion[];
  fuenteFinanciamientos: FuenteFinanciamiento[];
  fuenteFinanciamiento: FuenteFinanciamiento;
  fuenteF:FuenteFinanciamiento;
  organoFinanciadores: OrganoFinanciador[];
  organoFinanciador: OrganoFinanciador[];
  escalaSalariales: EscalaSalarial[];
  escalaSalarial: EscalaSalarial;
  detalleEscalaSalariales: DetalleEscalaSalarial[];
  detalleEscalaSalarial: DetalleEscalaSalarial;
  categorias: Categoria[];
  categoria: Categoria;
  gestion: Gestion;
  puestos: Puesto[];
  
  modalOptions: NgbModalOptions;
  modalOptionsPdf: NgbModalOptions;
  tituloPanel: string = 'DETALLE ESCALA SALARIAL';
  estadoBoton: boolean;
  total: number;
  titulo: string;
  nuevo: boolean;
  estadoPuesto: Boolean;
  parametro: Parametro = new Parametro();
  cargandoReporte: Boolean = false;
  reporteUrl: string;
  tituloReporte: string = 'Reporte de Escala Salarial';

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
    private escalaSalarialService: EscalasalarialService,
    private fuenteFinanciamientoService: FuentefinanciamientoService,
    private organoFinaciadorService: OrganofinanciadorService,
    private detalleEscalaSalarialService: DestalleescalasalarialService,
    private puestoService: PuestoService,
    private paginadorService: PaginadorService,
    private ngModal: NgbModal,
    private categoriaService: CategoriaService,
    private reporteService: ReportesService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false
    };

    this.modalOptionsPdf = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.getAllGestion();
    this.estadoBoton = true;
    this.estadoPuesto = true;
    this.getCategoriasVigentes();
    this.getAllFuenteFinanciamientoVigentes();
  }

  getAllGestion() {
    this.escalaSalarialService.getAllGestion().subscribe((response) => {
      this.gestiones = response;
    });
  }

  getAllFuenteFinanciamientoVigentes() {
    this.fuenteFinanciamientoService.getAllFuenteFinanciamientoVigentes()
    .subscribe((response) => {
      this.fuenteFinanciamientos = response;
    });
  }

  getOrganoFinanciadorByfuenteFinanciamiento(fuenteFinanciamiento) {
    this.detalleEscalaSalariales = [];
    this.organoFinanciadores = [];
    this.escalaSalariales = [];
    this.organoFinanciador = null;
    this.escalaSalarial = null;
    this.organoFinaciadorService.getOrganoFinanciadorByFuenteFinanciamiento(fuenteFinanciamiento)
    .subscribe((response) => {
      this.organoFinanciadores = response;
    });
  }

  getEscalaSalarial(gestion, organoFinanciador) {
    this.detalleEscalaSalariales = [];
    this.escalaSalariales = [];
    this.escalaSalarial = null;
    this.detalleEscalaSalarialService.getEscalaSalarialByGestionAndOrganoFinanciador(gestion, organoFinanciador)
    .subscribe((response) => {
      this.escalaSalariales = response;
    });
  }

  getBuscarDetalleEscalaSalarial() {

    this.detalleEscalaSalarialService.getDetalleEscalaSalarialByEscalaSalarial(
    this.escalaSalarial.idEscalaSalarial, 
    this.pagina)
    .pipe(
      tap((response) => {
        (response.content as DetalleEscalaSalarial[]).forEach((detalleEscalaSalarial) => {});
      })
    )
    .subscribe((response) => {
      this.detalleEscalaSalariales = response.content as DetalleEscalaSalarial[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  amDetalleEscalaSalarial(detalleEscalaSalarial, am, escalaSalarial) {
    
    this.escalaSalarial = escalaSalarial;
    this.puestos = [];

    if (detalleEscalaSalarial !== undefined) {
      this.titulo = "Edicion de detalle de escala salarial";
      this.detalleEscalaSalarial = detalleEscalaSalarial;
      console.log('ejecuto todos los puestos');
      this.getPuestos();
      this.estadoPuesto = true;
      this.nuevo = false;
    } else {
      this.titulo = "Nuevo Registro de detalle de escala salarial";
      this.detalleEscalaSalarial= new DetalleEscalaSalarial();
      console.log('ejecuto solo puestos libres');
      this.getPuestosByEscalaSalarial(this.escalaSalarial.idEscalaSalarial);
      this.estadoPuesto = false;
      this.nuevo = true;
    }

    this.ngModal.open(am, this.modalOptions);
  }

  getCategoriasVigentes() {
    this.categoriaService.getAllCategoriasVigentes("VIGENTE")
    .subscribe((response) => {
      this.categorias = response;
    });
  }

  getPuestosByEscalaSalarial(idEscalaSalarial) {
    this.puestoService.getPuestosByEscalaSalarial(idEscalaSalarial)
    .subscribe((response) => {
      this.puestos = response;
    });
  }

  getPuestos() {
    this.puestoService.getAllPuestos()
    .subscribe((response) => {
      this.puestos = response;
    })
  }

  create(): void {
    if (this.estadoBoton == true) {
      this.estadoBoton = false; 
      this.detalleEscalaSalarial.estado = this.escalaSalarial.estado;
      this.detalleEscalaSalarial.escalaSalarial = this.escalaSalarial;     
      this.detalleEscalaSalarialService.createDetalleEscalaSalarial(this.detalleEscalaSalarial).subscribe((response) => {
        this.close();
        this.getBuscarDetalleEscalaSalarial();
        Swal.fire({
          title: "Nuevo Registro",
          html: `<b>Detalle</b>: Se ha creado correctamente en la Base de Datos`,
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
    this.detalleEscalaSalarialService.updateDetalleEscalaSalarial(this.detalleEscalaSalarial).subscribe((response) => {
      this.close();
      this.getBuscarDetalleEscalaSalarial();
      Swal.fire(
        `Actualizacion`,
        `${response.mensaje}`,
        "success"
      );
    });
  }

  vaciarResultado(){
    this.detalleEscalaSalariales = [];
    this.fuenteFinanciamiento = null;
    this.organoFinanciador = null;
    this.escalaSalarial = null;
  }

  compararCategoria(o1: Categoria, o2: Categoria): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined? false: o1.idcategoria === o2.idcategoria;
  }

  compararPuesto(o1: Puesto, o2: Puesto): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined? false: o1.idpuesto === o2.idpuesto;
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBuscarDetalleEscalaSalarial();
  };

  getCargarReporte(mPdf) {
    this.ngModal.open(mPdf, this.modalOptionsPdf);
    this.cargandoReporte = true;
    this.deletehijo();
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteEscalaSalarial();
  }

  getReporteEscalaSalarial() {
    this.parametro.tipo = 'pdf';
    this.parametro.idEscalaSalarial = this.escalaSalarial.idEscalaSalarial;
    
    this.reporteService.postReporteEscalaSalarialPdf(this.parametro).pipe(
      catchError(e => {
        Swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargandoReporte = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/' + this.parametro.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargandoReporte = false;
      this.visualizarReporte();
    });
  }

  openModalPdf(mpdf) {
    this.ngModal.open(mpdf, this.modalOptionsPdf);
    this.getReporteEscalaSalarial();
  }

  visualizarReporte() {
    const reporte = document.createElement('embed');
    reporte.setAttribute('style', 'display:block;');
    reporte.src = this.reporteUrl;
    reporte.type = 'application/pdf';
    reporte.width = '100%';
    reporte.height = '600px';
    document.getElementById('pdfvizualizador').appendChild(reporte);
  }
}
