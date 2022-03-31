import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import Swal from 'sweetalert2';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Categoria } from '../../../entities/categoria';
import { EscalaSalarial } from '../../../entities/escalasalarial';
import { FuenteFinanciamiento } from '../../../entities/fuentefinanciamiento';
import { Gestion } from '../../../entities/gestion';
import { OrganoFinanciador } from '../../../entities/organofinanciador';
import { CategoriaService } from '../categoria/categoria.service';
import { FuentefinanciamientoService } from '../fuentefinanciamiento/fuentefinanciamiento.service';
import { EscalasalarialService } from './escalasalarial.service';

@Component({
  selector: 'app-escalasalarial',
  templateUrl: './escalasalarial.component.html',
  styleUrls: ["../../../components/paginador/paginador.component.css"],
})
export class EscalasalarialComponent implements OnInit {
  escalaSalarial:       EscalaSalarial;
  escalasSalariales:    EscalaSalarial[];
  total:                number;
  modalOptions:         NgbModalOptions;
  titulo:               String;
  nuevo:                Boolean;
  tituloPanel:          String = "ESCALA SALARIAL";
  estadoBoton:          boolean;
  gestiones:            Gestion[];
  gestion:              Gestion;
  categorias: Categoria[];
  categoria: Categoria;
  fuenteFinanciamientos: FuenteFinanciamiento[];
  fuenteFinanciamiento: FuenteFinanciamiento;
  organoFinanciadores: OrganoFinanciador[];
  organoFinanciador: OrganoFinanciador = new OrganoFinanciador();
  /*******Para paginador*******/
  buscar: any;
  paginas: number[];
  botonActivoPaginador: number = 0;
  parametrosBusqueda: object = {};
  /****************************/
  constructor(
    private escalaSalarialService: EscalasalarialService,
    private paginadorService: PaginadorService,
    private ngModal: NgbModal,
    private activateRoute: ActivatedRoute,
    private categoriaService: CategoriaService,
    private fuenteFinanciamientoService: FuentefinanciamientoService
  ) {
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
    };
   }

  ngOnInit() {
    this.getAllGestion();
    this.estadoBoton = true;
    this.getCategoriasVigentes();
    this.getAllFuenteFinanciamiento();
  }

  getAllGestion() {
    this.escalaSalarialService.getAllGestion().subscribe((response) => {
      this.gestiones = response;
    });
  }

  getBuscarEscalaSalarial(clave, valor, disparador, pagina, ejecutarBusqueda) {
    if (disparador != "disparador") {
      this.parametrosBusqueda[clave] = valor;
    }
    if (ejecutarBusqueda == true) {
      this.escalaSalarialService
        .getAllEscalaSalarialPage(pagina, this.parametrosBusqueda)
        .pipe(
          tap((response) => {
            (response.content as EscalaSalarial[]).forEach((escalaSalarial) => {});
          })
        )
        .subscribe((response) => {          
          this.escalasSalariales = response.content as EscalaSalarial[];
          this.total = this.escalasSalariales.length;
          this.estadoBoton = true;
          this.botonActivoPaginador = pagina + 1;
          this.paginas = this.paginadorService.ordenarPaginador(pagina,response.totalPages);
          this.paginas.reverse();
        });
    }
  }

  amEscalaSalarial(descalaSalarial, amescalaSalarial, gestion) {
    this.ngModal.open(amescalaSalarial, this.modalOptions);
    this.gestion = gestion;
    this.fuenteFinanciamientos = [];
    this.getAllFuenteFinanciamiento();
    this.organoFinanciadores = [];
    if (descalaSalarial !== undefined) {
      this.titulo = "Edicion de Cargo";
      this.escalaSalarial = descalaSalarial;
      this.nuevo = false;
    } else {
      this.titulo = "Nuevo Cargo";
      this.escalaSalarial = new EscalaSalarial();
      this.nuevo = true;
    }
  }

  create(): void {
    if (this.estadoBoton == true) {
      this.escalaSalarial.gestion = this.gestion;
      this.estadoBoton = false;
      this.escalaSalarial.estado = 'BORRADOR';
      this.escalaSalarialService.createEscalaSalarial(this.escalaSalarial).subscribe((response) => {
        this.close();
        this.getBuscarEscalaSalarial("idGestion", this.gestion.idGestion, "busqueda", 0, true);
        Swal.fire({
          title: "Nuevo Registro",
          html: `<b>${response.EscalaSalarial.denominacionPuesto}</b>: Se ha creado correctamente en la Base de Datos`,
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

  aprobarEscalaSalarial(escalaSalarial) {
    Swal.fire({
      title: "Estás seguro?",
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, Aprobar Escala Salarial!",
    }).then((result) => {
      if (result.value) {
        this.escalaSalarial = escalaSalarial;
        this.escalaSalarial.estado = 'APROBADO';
        this.escalaSalarialService
          .updateEscalaSalarial(escalaSalarial)
          .subscribe((response) => {
            this.getBuscarEscalaSalarial("idGestion", this.gestion.idGestion, "busqueda", 0, true);
            Swal.fire("Aprobado!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  ponerVigenteEscalaSalarial(escalaSalarial) {
    Swal.fire({
      title: "Estás seguro?",
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, Poner en Vigencia!",
    }).then((result) => {
      if (result.value) {
        this.escalaSalarialService.getEscalaSalarial(escalaSalarial)
        .subscribe((response)=>{
          if(response){
            Swal.fire('Operación no válida!', `Ya existe una Escala Salarial Vigente`, 'info');
            
          }else{
            this.escalaSalarial = escalaSalarial;
            this.escalaSalarial.estado = 'VIGENTE';
            this.escalaSalarialService
            .updateEscalaSalarial(escalaSalarial)
            .subscribe((response) => {
              this.getBuscarEscalaSalarial("", "*", "busqueda", 0, true);
              Swal.fire("Vigente!", `${response.mensaje}`, "success");
            });
          }
        });
      }
    });
  }

  anularEscalaSalarial(escalaSalarial) {
    Swal.fire({
      title: "Estás seguro?",
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, Anular Escala Salarial!",
    }).then((result) => {
      if (result.value) {
        this.escalaSalarial = escalaSalarial;
        this.escalaSalarial.fechaFin = new Date();
        this.escalaSalarial.estado = 'ANULADO';
        this.escalaSalarialService
          .updateEscalaSalarial(escalaSalarial)
          .subscribe((response) => {
            this.getBuscarEscalaSalarial("", "*", "busqueda", 0, true);
            Swal.fire("Anular!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  getCategoriasVigentes() {
    this.categoriaService.getAllCategoriasVigentes("VIGENTE").subscribe((response) => {
      this.categorias = response;
    });
  }

  getAllFuenteFinanciamiento() {
    this.fuenteFinanciamientoService.getAllFuenteFinanciamientoVigentes().subscribe((response) => {
      this.fuenteFinanciamientos = response;
    });
  }

  compararFuenteFinanciamiento(o1: FuenteFinanciamiento, o2: FuenteFinanciamiento): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined? false: o1.idFuenteFinanciamiento === o2.idFuenteFinanciamiento;
  }

  getOrganoFinanciador(fuenteFinanciamiento) {
    this.escalaSalarialService.getOrganoFinanciadorByFuenteFinanciamiento(fuenteFinanciamiento).subscribe((response) => {
      this.organoFinanciadores = response;
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

}
