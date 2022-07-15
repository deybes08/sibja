import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Pais } from '../../../entities/Pais';
import { PaisService } from './pais.service';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';

@Component({
  selector: 'app-pais',
  templateUrl: './pais.component.html'
})
export class PaisComponent implements OnInit {

  paises: Pais[];
  pais: Pais;

  modalOptions: NgbModalOptions;
  tituloModal: string;
  tituloPanel: string = 'PAIS';
  total: number = 0;
  nuevo: boolean;
  estadoBoton: boolean = true;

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
    private paisService: PaisService,
    private ngModal: NgbModal
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.buscar = '';
    this.getBuscarPais();
  }

  getBuscarPais() {
    this.paisService.getFindPais(
      this.pagina,this.buscar == '' ? '*' : this.buscar)
    .pipe(
      tap(response => {
        (response.content as Pais[]).forEach(pais => {});
      })
    ).subscribe(response => {
      this.paises = response.content as Pais[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  amPais (pais, am) {
    this.ngModal.open(am, this.modalOptions);
    if (pais !== undefined) {
      this.tituloModal = 'Edición De Registro';
      this.pais = pais;
      this.nuevo = false;
    } else {
      this.tituloModal = 'Nuevo Registro';
      this.pais = new Pais();
      this.nuevo = true;
    }
  }


  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;

      this.pais.estado = true;
      this.paisService.createPais(this.pais)
      .subscribe((response) => {
        this.getBuscarPais();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.pais.descripcionPais}</b> : ${response.mensaje}`,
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

  habilitarPais(pais) {
    this.pais = pais;
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, habilitar el Pais!'
    })
    .then((result) => {
      if (result.value) {
        this.pais.estado = true;
        this.paisService.updatePais(pais)
        .subscribe((response) => {
          this.getBuscarPais();
          swal.fire('Pais Habilitado!', `${response.mensaje}`, 'success');
        });
        
      }
    });
  }

  deshabilitarPais(pais) {
    this.pais = pais;
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, deshabilitar el Pais!'
    })
    .then((result) => {
      if (result.value) {
        this.pais.estado = false;
        this.paisService.updatePais(pais)
        .subscribe((response) => {
          this.getBuscarPais();
          swal.fire('Pais deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  update(): void {
    this.paisService.updatePais(this.pais)
    .subscribe((response) => {
      this.close();
      this.getBuscarPais();
      swal.fire('Actualizacion', `<b>Pais: ${this.pais.descripcionPais}</b> ${response.mensaje}`, 'success');
    });
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getBuscarPais();
  }

  close() {
    this.ngModal.dismissAll();
  }

}
