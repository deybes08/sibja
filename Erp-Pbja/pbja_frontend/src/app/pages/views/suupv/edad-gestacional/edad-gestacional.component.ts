import { Component, OnInit } from '@angular/core';
import { EdadGestacional } from '../../../../entities/suppv/EdadGestacional';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { EdadGestacionalService } from './edad-gestacional.service';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';

@Component({
  selector: 'app-edad-gestacional',
  templateUrl: './edad-gestacional.component.html',
  styleUrls: ['./edad-gestacional.component.css']
})
export class EdadGestacionalComponent implements OnInit {

  edadGestacionales: EdadGestacional[];
  edadGestacional: EdadGestacional;

  modalOptions: NgbModalOptions;

  tituloPanel: string = 'Lista edad gestacional';
  tituloModal: string;
  total: number;
  nuevo: Boolean = false;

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
    private edadGestacionalService: EdadGestacionalService,
    private ngModal: NgbModal
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };

  }

  ngOnInit() {
    this.getBuscarEdadGestacional();
  }

  getBuscarEdadGestacional() {
    this.edadGestacionalService.getAllEdadGestacionalActivos(
      this.pagina,this.buscar == '' ? '*' : this.buscar)
    .pipe(
      tap(response => {
        (response.content as EdadGestacional[]).forEach(edadGestacional => {});
      })
    ).subscribe(response => {
      this.edadGestacionales = response.content as EdadGestacional[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  amEdadGestacional(edadGestacional, am) {
    this.ngModal.open(am, this.modalOptions);
    if (edadGestacional !== undefined) {
      this.tituloModal = 'Editar edad gestacional';
      this.edadGestacional = edadGestacional;
      this.nuevo = false;
    } else {
      this.tituloModal = 'Nueva edad gestacional';
      this.edadGestacional = new EdadGestacional();
      this.nuevo = true;
    }
  }

  create(): void {

    this.edadGestacionalService.createEdadGestacional(this.edadGestacional)
    .subscribe((response) => {

      this.getBuscarEdadGestacional();
      this.close();

      swal.fire({
        title: 'Nuevo Registro',
        html:
        `<b>${response.edadGestacional.mesGestacion}</b> : ${response.mensaje}`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      });
    });
    
  }

  update(): void {
    this.edadGestacionalService.updateEdadGestacional(this.edadGestacional)
    .subscribe((response) => {
      this.close();
      this.getBuscarEdadGestacional();
      swal.fire('Actualizacion', `<b>Pais: ${this.edadGestacional.descripcion}</b> ${response.mensaje}`, 'success');
    });
  }

  habilitarEdadGestacional(edadGestacional) {
    this.edadGestacional = edadGestacional;
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Dar de alta la edad gestacional!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de alta!'
    })
    .then((result) => {
      if (result.value) {
        this.edadGestacional.estado = true;
        this.edadGestacionalService.updateEdadGestacional(edadGestacional)
        .subscribe((response) => {
          this.getBuscarEdadGestacional();
          swal.fire('Pais Habilitado!', `${response.mensaje}`, 'success');
        });

      }
    });
  }

  deshabilitarEdadGestacional(edadGestacional) {
    this.edadGestacional = edadGestacional;
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Dar de baja la edad gestacional!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de baja!'
    })
    .then((result) => {
      if (result.value) {
        this.edadGestacional.estado = false;
        this.edadGestacionalService.updateEdadGestacional(edadGestacional)
        .subscribe((response) => {
          this.getBuscarEdadGestacional();
          swal.fire('Pais deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getBuscarEdadGestacional();
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
