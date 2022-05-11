import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { FuentefinanciamientoService } from './fuentefinanciamiento.service';
import swal from 'sweetalert2';
import { FuenteFinanciamiento } from '../../../entities/fuentefinanciamiento';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { tap } from 'rxjs/operators';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-fuentefinanciamiento',
  templateUrl: './fuentefinanciamiento.component.html'
})
export class FuentefinanciamientoComponent implements OnInit {

  tituloPanel: string = "FUENTE FINANCIAMIENTOS";
  fuenteFinanciamientos: FuenteFinanciamiento[];
  fuenteFinanciamiento: FuenteFinanciamiento;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;  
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

  constructor(private fuenteFinanciamientoService: FuentefinanciamientoService, private ngModal:NgbModal, private paginadorService: PaginadorService) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
   }

  ngOnInit() {
    this.buscar = '';
    this.getBuscarFuenteFinanciamiento();
    this.estadoBoton = true;
  }

  getAllFuenteFinanciamientos() {
    this.fuenteFinanciamientoService.getAllFuenteFinanciamiento()
    .subscribe((response) => {
      this.fuenteFinanciamientos = response;
      this.total = this.fuenteFinanciamientos.length;
    });
  }

  getBuscarFuenteFinanciamiento() {

    this.fuenteFinanciamientoService.getAllFuenteFinanciamientoPage(
    this.buscar == '' ? '*' : this.buscar, 
    this.pagina)
    .pipe(
      tap(response => {
        (response.content as FuenteFinanciamiento[]).forEach(cargo => {});
      })
    ).subscribe(response => {
      this.fuenteFinanciamientos = response.content as FuenteFinanciamiento[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  amFuenteFinanciamiento(fuenteFinanciamiento, am){
    this.ngModal.open(am, this.modalOptions);    
    if (fuenteFinanciamiento !== undefined) {      
      this.titulo = 'Edicion de Fuente Financiamiento';
      this.fuenteFinanciamiento = fuenteFinanciamiento;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Fuente de Financiamiento';
      this.fuenteFinanciamiento = new FuenteFinanciamiento();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;      
      this.fuenteFinanciamientoService.createFuenteFinanciamiento(this.fuenteFinanciamiento)
      .subscribe((response) => {
        this.close();
        this.getAllFuenteFinanciamientos();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.fuenteFinanciamiento.fuenteFinanciamiento}</b> : ${response.mensaje}`,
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

  update(): void {
    this.fuenteFinanciamientoService.updateFuenteFinanciamiento(this.fuenteFinanciamiento)
    .subscribe((response) => {
      this.close();
      this.getAllFuenteFinanciamientos();
      swal.fire('Actualizacion', `<b>${response.fuenteFinanciamiento.fuenteFinanciamiento}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(fuenteFinanciamiento) {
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
        fuenteFinanciamiento.estadoRegistro = false;
        this.fuenteFinanciamientoService
          .updateFuenteFinanciamiento(fuenteFinanciamiento)
          .subscribe((response) => {
            this.getBuscarFuenteFinanciamiento();
            Swal.fire("Eliminado!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  anularFuenteFinanciamiento(fuenteFinanciamiento) {
    Swal.fire({
      title: "Estás seguro?",
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, Anular Categoria!",
    }).then((result) => {
      if (result.value) {
        this.fuenteFinanciamiento = fuenteFinanciamiento;
        this.fuenteFinanciamiento.estado = "ANULADO";
        this.fuenteFinanciamientoService
          .updateFuenteFinanciamiento(this.fuenteFinanciamiento)
          .subscribe((response) => {
            this.getBuscarFuenteFinanciamiento();
            Swal.fire("Anulado!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  aprobarFuenteFinanciamiento(fuenteFinanciamiento) {
    Swal.fire({
      title: "Estás seguro?",
      text: "¡No podrás revertir esto!",
      icon: "warning",
      showCancelButton: true,
      confirmButtonColor: "#00acac",
      cancelButtonColor: "#d33",
      confirmButtonText: "Si, Aprobar!",
    }).then((result) => {
      if (result.value) {
        this.fuenteFinanciamiento = fuenteFinanciamiento;
        this.fuenteFinanciamiento.estado = "APROBADO";
        this.fuenteFinanciamientoService
          .updateFuenteFinanciamiento(this.fuenteFinanciamiento)
          .subscribe((response) => {
            this.getBuscarFuenteFinanciamiento();
            Swal.fire("Aprobado!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  ponerVigenteFuenteFinanciamiento(fuenteFinanciamiento) {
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
        this.fuenteFinanciamiento = fuenteFinanciamiento;
        this.fuenteFinanciamiento.estado = "VIGENTE";
        this.fuenteFinanciamientoService
          .updateFuenteFinanciamiento(this.fuenteFinanciamiento)
          .subscribe((response) => {
            this.getBuscarFuenteFinanciamiento();
            Swal.fire("Aprobado!", `${response.mensaje}`, "success");
          });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBuscarFuenteFinanciamiento();
  };

}
