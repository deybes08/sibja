import { Component, OnInit } from '@angular/core';
import { tap } from 'rxjs/operators';
import { TipoArea } from './../../../../entities/suppv/tipoArea';
import { TipoAreaService } from './tipo-area.service';
import swal from 'sweetalert2';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';

@Component({
  selector: 'app-tipo-area',
  templateUrl: './tipo-area.component.html'
})
export class TipoAreaComponent implements OnInit {

  tipoAreas: TipoArea[];
  tipoArea: TipoArea;
  total: number = 0;
  tituloPanel: string = 'Tipo de Áreas';
  tituloModal: string;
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
    private ngModal: NgbModal,
    private tipoAreaService: TipoAreaService
  ) { 
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.getAllTipoArea();
  }

  getAllTipoArea() {
    this.tipoAreaService.getBuscarTipoAreaByDescripcion(this.pagina,this.buscar == '' ? '*' : this.buscar)
    .pipe(
      tap(response => {
        (response.content as TipoArea[]).forEach(tipoArea => {});
      })
    ).subscribe(response => {
      this.tipoAreas = response.content as TipoArea[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  amTipoArea (tipoArea, am) {
    this.ngModal.open(am, this.modalOptions);
    if (tipoArea !== undefined) {
      this.tituloModal = 'Edición De Registro';
      this.tipoArea = tipoArea;
      this.nuevo = false;
    } else {
      this.tituloModal = 'Nuevo Registro';
      this.tipoArea = new TipoArea();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;
      this.tipoArea.estado = true;
      this.tipoAreaService.createTipoArea(this.tipoArea)
      .subscribe((response) => {
        this.getAllTipoArea();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.tipoArea.descripcion}</b> : ${response.mensaje}`,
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
    this.tipoAreaService.updateTipoArea(this.tipoArea)
    .subscribe((response) => {
      this.close();
      this.getAllTipoArea();
      swal.fire('Actualizacion', `Tipo área <b>${this.tipoArea.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  deshabilitar(tipoArea) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡De dar de Baja!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de baja!'
    })
    .then((result) => {
      if (result.value) {
        tipoArea.estado = false;
        this.tipoAreaService.updateTipoArea(tipoArea)
        .subscribe((response) => {
          this.getAllTipoArea();
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  habilitar(tipoArea) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡Dar de alta!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, dar de Alta!'
    })
    .then((result) => {
      if (result.value) {
        tipoArea.estado = true;
        this.tipoAreaService.updateTipoArea(tipoArea)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllTipoArea();
        })
      }
    });
  }

  close() {
    this.ngModal.dismissAll();
  }
}
