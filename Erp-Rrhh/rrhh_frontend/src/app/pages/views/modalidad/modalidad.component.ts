import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import { Modalidad } from '../../../entities/Modalidad';
import { ModalidadService } from './modalidad.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-modalidad',
  templateUrl: './modalidad.component.html'
})
export class ModalidadComponent implements OnInit {

  modalidades: Modalidad[];
  modalidad: Modalidad;

  title: string = 'Modalidades de Estudio';
  tituloModal: string;
  total: number = 0;
  nuevo: Boolean = false;
  estadoBoton: Boolean = true;
  modalOptions: NgbModalOptions;

  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;

  buscar:string = '';
  estado:string;
  pageSize:number;
  /*****************************/


  constructor(
    private modalidadService: ModalidadService,
    private ngModal: NgbModal

  ) { 
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };

  }

  ngOnInit() {
    this.getBuscarModalidad();
  }

  getBuscarModalidad() {
    this.modalidadService.getFindModalidad(
      this.pagina,this.buscar == '' ? '*' : this.buscar)
    .pipe(
      tap(response => {
        (response.content as Modalidad[]).forEach(modalidad => {});
      })
    ).subscribe(response => {
      this.modalidades = response.content as Modalidad[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  amModalidad(modalidad, am) {
    this.ngModal.open(am, this.modalOptions);
    if (modalidad !== undefined) {
      this.tituloModal = 'Edición De Registro';
      this.modalidad = modalidad;
      this.nuevo = false;
    } else {
      this.tituloModal = 'Nuevo Registro';
      this.modalidad = new Modalidad();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;

      this.modalidadService.createModalidad(this.modalidad)
      .subscribe((response) => {
        this.getBuscarModalidad();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.modalidad.descripcion}</b> : ${response.mensaje}`,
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
    this.modalidadService.updateModalidad(this.modalidad)
    .subscribe((response) => {
      this.close();
      this.getBuscarModalidad();
      swal.fire('Actualizacion', `<b>Pais: ${this.modalidad.descripcion}</b> ${response.mensaje}`, 'success');
    });
  }

  habilitarModalidad(modalidad) {
    this.modalidad = modalidad;
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Dar de alta la modalidad de estudio!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de alta!'
    })
    .then((result) => {
      if (result.value) {
        this.modalidad.estado = true;
        this.modalidadService.updateModalidad(modalidad)
        .subscribe((response) => {
          this.getBuscarModalidad();
          swal.fire('Pais Habilitado!', `${response.mensaje}`, 'success');
        });
        
      }
    });
  }

  deshabilitarModalidad(modalidad) {
    this.modalidad = modalidad;
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Dar de baja la modalidad de estudio!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de baja!'
    })
    .then((result) => {
      if (result.value) {
        this.modalidad.estado = false;
        this.modalidadService.updateModalidad(modalidad)
        .subscribe((response) => {
          this.getBuscarModalidad();
          swal.fire('Pais deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getBuscarModalidad();
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
