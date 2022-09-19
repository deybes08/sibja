import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { CausaAutorizacionSubsidio } from '../../../entities/CausaAutorizacionSubsidio';
import { CausaAutorizacionSubsidioService } from './causa-autorizacion-subsidio.service';

@Component({
  selector: 'app-causa-autorizacion-subsidio',
  templateUrl: './causa-autorizacion-subsidio.component.html',
  styles: []
})
export class CausaAutorizacionSubsidioComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  causaAutorizacionSubsidios: CausaAutorizacionSubsidio[];
  causaAutorizacionSubsidio: CausaAutorizacionSubsidio;
  nuevo: boolean;
  titulomodal: string;
  modalOptions: NgbModalOptions;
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
    private causaAutorizacionSubsidioService: CausaAutorizacionSubsidioService, 
    private ngModal: NgbModal
    ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina Causa Autorización Subsidio';
    this.buscar = '';
    this.getAllCausaAutorizacionSubsidio();
  }
  
  getAllCausaAutorizacionSubsidio() {
      this.causaAutorizacionSubsidioService.getAllCausaAutorizacionSubsidios(this.pagina,this.buscar == '' ? '*' : this.buscar)
      .pipe(
        tap(response => {
          (response.content as CausaAutorizacionSubsidio[]).forEach(causa => {});
        })
      ).subscribe(response => {
        this.causaAutorizacionSubsidios = response.content as CausaAutorizacionSubsidio[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }

  amCausaAutorizacionSubsidio (causaAutorizacionSubsidio, am) {
    this.ngModal.open(am, this.modalOptions);
    if (causaAutorizacionSubsidio !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.causaAutorizacionSubsidio = causaAutorizacionSubsidio;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.causaAutorizacionSubsidio = new CausaAutorizacionSubsidio();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;

      this.causaAutorizacionSubsidio.estado = true;
      this.causaAutorizacionSubsidioService.createCausaAutorizacionSubsidio(this.causaAutorizacionSubsidio)
      .subscribe((response) => {
        this.getAllCausaAutorizacionSubsidio();
        this.close();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.causaAutorizacionSubsidio.descripcion}</b> : ${response.mensaje}`,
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
    this.causaAutorizacionSubsidioService.updateCausaAutorizacionSubsidio(this.causaAutorizacionSubsidio)
    .subscribe((response) => {
      this.close();
      this.getAllCausaAutorizacionSubsidio();
      swal.fire('Actualizacion', `<b>Causa</b> : ${response.mensaje}`, 'success');
    });
  }

  deshabilitar(causaAutorizacionSubsidio) {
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
        causaAutorizacionSubsidio.estado = false;
        this.causaAutorizacionSubsidioService.updateCausaAutorizacionSubsidio(causaAutorizacionSubsidio)
        .subscribe((response) => {
          this.getAllCausaAutorizacionSubsidio();
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  habilitar(causaAutorizacionSubsidio) {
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
        causaAutorizacionSubsidio.estado = true;
        this.causaAutorizacionSubsidioService.updateCausaAutorizacionSubsidio(causaAutorizacionSubsidio)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllCausaAutorizacionSubsidio();
        })
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllCausaAutorizacionSubsidio();
  }

  close() {
    this.getAllCausaAutorizacionSubsidio();
    this.ngModal.dismissAll();
  }

}
