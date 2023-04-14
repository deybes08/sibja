import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import { DetalleRequisito } from '../../../entities/DetalleRequisito';
import { Gestion } from '../../../entities/gestion';
import { Requisito } from '../../../entities/requisito';
import { GestionService } from '../gestion/gestion.service';
import { RequisitoService } from '../requisito/requisito.service';
import { DetalleRequisitoService } from './detalle-requisito.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-detalle-requisito',
  templateUrl: './detalle-requisito.component.html',
  styleUrls: ["./detalle-requisito.css"],
})
export class DetalleRequisitoComponent implements OnInit {

  gestiones: Gestion[];
  gestion: Gestion = new Gestion();
  detalleRequisitos: DetalleRequisito[];
  requisitosSinAsignar: Requisito[];
  requisito: Requisito;
  requisitosAsignados: DetalleRequisito[];
  detalleRequisito: DetalleRequisito = new DetalleRequisito();

  modalOptions: NgbModalOptions;
  tituloPanel: string = 'Detalle de requisitos por gestión';
  total: number = 0;
  titulo: string;
  estadoBoton: Boolean;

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
    private gestionService: GestionService,
    private detalleRequisitoService: DetalleRequisitoService,
    private ngModal:NgbModal,
    private requisitoService: RequisitoService
  ) { 
    this.modalOptions={
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.getAllGestion();
    this.estadoBoton = true;
  }

  agregarDetalleRequisito(addDetalleRequisito){
    this.getRequisitoSinAsignarByGestion();
    this.getDetalleRequisitoAsignados();
    this.ngModal.open(addDetalleRequisito, this.modalOptions);
    this.titulo = `Agregar requisito a la gestion: ${this.gestion.gestion}`;    
  }

  getAllGestion() {
    this.gestionService.getAllGestion()
    .subscribe((response) => {
      this.gestiones = response;
      this.total = this.gestiones.length;
    });
  }

  getRequisitoSinAsignarByGestion() {
    this.requisitosSinAsignar = [];
    this.requisito = null;

    this.requisitoService.getRequisitoByGestionSinAsignar(this.gestion)
    .subscribe((response) => {
      this.requisitosSinAsignar = response;
    });
  }

  getDetalleRequisitoByGestion() {

    this.detalleRequisitoService.getDetalleRequisitoByGestion(
      this.gestion,
      this.pagina)
    .pipe(
      tap(response => {
        (response.content as DetalleRequisito[]).forEach(DetalleRequisito => {});
      })
    ).subscribe(response => {
      this.detalleRequisitos = response.content as DetalleRequisito[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    }); 
  }

  getDetalleRequisitoAsignados() {
    this.detalleRequisitoService.getDetalleRequisitoAsignado(this.gestion)
    .subscribe((response) => {
      this.requisitosAsignados = response;
    });
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.detalleRequisito.estado = true;
      this.detalleRequisito.gestion = this.gestion;
      this.detalleRequisitoService.createDetalleRequisito(this.detalleRequisito)
      .subscribe((response) => {
        this.getDetalleRequisitoAsignados();
        this.getDetalleRequisitoByGestion()
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${this.detalleRequisito.requisito.descripcion}</b> : ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            this.estadoBoton = true;
          }
        });
      });
    } 
  }

  darAlta(detalleRequisito) {
    swal.fire({
      title: "Estás seguro?",
      text: "¡Daras de alta al requisito!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, dar de alta!",
    }).then((result) => {
      if (result.value) {
        detalleRequisito.estado = true;
        this.detalleRequisitoService.updateDetalleRequisito(detalleRequisito).subscribe((response) => {
          this.getDetalleRequisitoByGestion();
          swal.fire("Activado!", `${response.mensaje}`, "success");
        });
      }
    });
  }

  darBaja(detalleRequisito) {
    swal.fire({
      title: "Estás seguro?",
      text: "¡Daras de baja al requisito!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, dar de baja!",
    }).then((result) => {
      if (result.value) {
        detalleRequisito.estado = false;
        this.detalleRequisitoService.updateDetalleRequisito(detalleRequisito).subscribe((response) => {
          this.getDetalleRequisitoByGestion();
          swal.fire("Inactivado!", `${response.mensaje}`, "success");
        });
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getDetalleRequisitoByGestion();
  };

  close(): void {
    this.ngModal.dismissAll();
  }
}
