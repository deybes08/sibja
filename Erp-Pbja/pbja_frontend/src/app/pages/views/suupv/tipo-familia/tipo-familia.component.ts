import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { TipoFamiliaService } from './tipo-familia.service';
import swal from 'sweetalert2';
import { TipoFamilia } from '../../../../entities/suppv/tipoFamilia';

@Component({
  selector: 'app-tipo-familia',
  templateUrl: './tipo-familia.component.html',
  styles: []
})
export class TipoFamiliaComponent implements OnInit {

  tituloPanel: string = "TIPOS DE FAMILIA";
  titulo: string;
  tiposFamilia: TipoFamilia[];
  tipoFamilia: TipoFamilia = new TipoFamilia();
  total: number;
  nuevo: Boolean;
  modalOptions: NgbModalOptions;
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
  /****************************/

  constructor(private tipoFamiliaService: TipoFamiliaService, private ngModal:NgbModal) { }

  ngOnInit() {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };

    this.buscar = '';
    this.estadoBoton = true;

    this.getTipoFamiliasByDescripcion();
  }

  amTipoFamilia(tipoFamilia, am){
    this.ngModal.open(am, this.modalOptions);
    if (tipoFamilia !== undefined) {
      this.titulo = 'Edicion de Registro';
      this.tipoFamilia = tipoFamilia;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.tipoFamilia = new TipoFamilia();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.tipoFamilia.estado = true;
      this.tipoFamiliaService.createTipoFamilia(this.tipoFamilia)
      .subscribe((response) => {
        this.close();
        this.getTipoFamiliasByDescripcion();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.tipoFamilia.descripcionTipoFamilia}</b> : ${response.mensaje}`,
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
    this.tipoFamiliaService.updateTipoFamilia(this.tipoFamilia)
    .subscribe((response) => {
      this.close();
      this.getTipoFamiliasByDescripcion();
      swal.fire('Actualizacion', `<b>${response.tipoFamilia.descripcionTipoFamilia}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(tipoFamilia) {
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, elimínalo!'
    })
    .then((result) => {
      if (result.value) {
        this.tipoFamiliaService.deleteTipoFamilia(tipoFamilia)
        .subscribe((response) => {
          //this.getAllGestion();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  getTipoFamiliasByDescripcion() {
    this.tipoFamiliaService.getTipoFamiliaByDescripcion(this.buscar == '' ? '*' : this.buscar, this.pagina)
    .subscribe((response) => {
      this.tiposFamilia = response.content;
      this.total = this.tiposFamilia.length;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
