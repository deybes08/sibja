import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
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
  
  modalOptions: NgbModalOptions;
  tituloPanel: string = 'DETALLE ESCALA SALARIAL';
  estadoBoton: boolean;
  total: number;
  titulo: string;
  nuevo: boolean;

  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
  /****************************/

  constructor(
    private escalaSalarialService: EscalasalarialService,
    private fuenteFinanciamientoService: FuentefinanciamientoService,
    private organoFinaciadorService: OrganofinanciadorService,
    private detalleEscalaSalarialService: DestalleescalasalarialService,
    private paginadorService: PaginadorService,
    private ngModal: NgbModal,
    private categoriaService: CategoriaService) {
      this.modalOptions = {
        backdrop: "static",
        backdropClass: "customBackdrop",
        keyboard: false
      };
    }

  ngOnInit() {
    this.getAllGestion();
    this.estadoBoton = true;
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
    this.organoFinanciadores = [];
    this.escalaSalariales = [];
    this.organoFinaciadorService.getOrganoFinanciadorByFuenteFinanciamiento(fuenteFinanciamiento)
    .subscribe((response) => {
      this.organoFinanciadores = response;
    });
  }

  getEscalaSalarial(gestion, organoFinanciador) {
    this.escalaSalariales = [];
    this.detalleEscalaSalarialService.getEscalaSalarialByGestionAndOrganoFinanciador(gestion, organoFinanciador)
    .subscribe((response) => {
      this.escalaSalariales = response;
    });
  }

  getBuscarDetalleEscalaSalarial(clave, valor, disparador, pagina, ejecutarBusqueda) {
    if (disparador != "disparador") {
      this.parametrosBusqueda[clave] = valor;
    }
    if (ejecutarBusqueda == true) {
      this.detalleEscalaSalarialService
        .getDetalleEscalaSalarialByEscalaSalarial(pagina, this.parametrosBusqueda)
        .pipe(
          tap((response) => {
            (response.content as DetalleEscalaSalarial[]).forEach((detalleEscalaSalarial) => {});
          })
        )
        .subscribe((response) => {
          this.detalleEscalaSalariales = response.content as DetalleEscalaSalarial[];
          this.total = this.detalleEscalaSalariales.length;
          this.botonActivoPaginador = pagina + 1;
          this.paginas = this.paginadorService.ordenarPaginador(pagina,response.totalPages);
          this.paginas.reverse();
        });
    }
  }

  amDetalleEscalaSalarial(detalleEscalaSalarial, am, escalaSalarial) {
    this.ngModal.open(am, this.modalOptions);
    this.escalaSalarial = escalaSalarial;
    if (detalleEscalaSalarial !== undefined) {
      this.titulo = "Edicion de Cargo";
      this.detalleEscalaSalarial = detalleEscalaSalarial;
      this.nuevo = false;
    } else {
      this.titulo = "Nuevo Cargo";
      this.detalleEscalaSalarial= new DetalleEscalaSalarial();
      this.nuevo = true;
    }
  }

  getCategoriasVigentes() {
    this.categoriaService.getAllCategoriasVigentes("VIGENTE")
    .subscribe((response) => {
      this.categorias = response;
    });
  }

  create(): void {
    if (this.estadoBoton == true) {
      this.estadoBoton = false; 
      this.detalleEscalaSalarial.estado = this.escalaSalarial.estado;
      this.detalleEscalaSalarial.escalaSalarial = this.escalaSalarial;     
      this.detalleEscalaSalarialService.createDetalleEscalaSalarial(this.detalleEscalaSalarial).subscribe((response) => {
        this.close();
        this.getBuscarDetalleEscalaSalarial("idEscalaSalarial", this.escalaSalarial.idEscalaSalarial, "busqueda", 0, true);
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

  compararCategoria(o1: Categoria, o2: Categoria): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined? false: o1.idcategoria === o2.idcategoria;
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
