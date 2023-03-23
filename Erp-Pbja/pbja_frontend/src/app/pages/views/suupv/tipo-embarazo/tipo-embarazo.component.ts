import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { TipoEmbarazo } from '../../../../entities/suppv/tipoEmbarazo';
import { TipoEmbarazoService } from './tipo-embarazo.service';

@Component({
  selector: 'app-tipo-embarazo',
  templateUrl: './tipo-embarazo.component.html',
  styles: []
})
export class TipoEmbarazoComponent implements OnInit {

  tiposEmbarazo: TipoEmbarazo[];
  tipoEmbarazo: TipoEmbarazo;

  tituloPanel: string = 'REGISTRO DE TIPOS DE EMBARAZO';
  total: number = 0;
  titulo: string;
  nuevo: boolean;
  estadoBoton: boolean;

  modalOptions: NgbModalOptions;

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
    private tipoEmbarazoService: TipoEmbarazoService, 
    private ngModal:NgbModal
  ) { }

  ngOnInit() {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };

    this.buscar = '';
    this.estadoBoton = true;
    this.getBuscarTipoEmbarazo();
  }

  getBuscarTipoEmbarazo() {
    this.tipoEmbarazoService.getTipoEmbarazo(
    this.buscar == '' ? '*' : this.buscar, 
    this.pagina)
    .pipe(
      tap(response => {
        (response.content as TipoEmbarazo[]).forEach(TipoEmbarazo => {});
      })
    ).subscribe(response => {
      this.tiposEmbarazo = response.content as TipoEmbarazo[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    }); 
  }

  amTipoEmbarazo(tipoEmbarazo, am){
    this.ngModal.open(am, this.modalOptions);    
    if (tipoEmbarazo !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.tipoEmbarazo = tipoEmbarazo;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.tipoEmbarazo = new TipoEmbarazo();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true ){
      this.estadoBoton = false;
      this.tipoEmbarazo.estado = true;
      this.tipoEmbarazoService.createTipoEmbarazo(this.tipoEmbarazo)
      .subscribe((response) => {
        this.close();
        this.getBuscarTipoEmbarazo();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.tipoEmbarazo.descripcion}</b> : ${response.mensaje}`,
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
    this.tipoEmbarazoService.updateTipoEmbarazo(this.tipoEmbarazo)
    .subscribe((response) => {
      this.close();
      this.getBuscarTipoEmbarazo();
      swal.fire('Actualizacion', `<b>${response.TipoEmbarazo.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  deshabilitar(tipoEmbarazo) {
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
        tipoEmbarazo.estado = false;
        this.tipoEmbarazoService.updateTipoEmbarazo(tipoEmbarazo)
        .subscribe((response) => {
          this.getBuscarTipoEmbarazo();
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  habilitar(tipoEmbarazo) {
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
        tipoEmbarazo.estado = true;
        this.tipoEmbarazoService.updateTipoEmbarazo(tipoEmbarazo)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getBuscarTipoEmbarazo();
        })
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event-1; 
    this.getBuscarTipoEmbarazo();
  };

  close(): void {
    this.ngModal.dismissAll();
  }

}
