import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { TipoPuntoDistribucion } from '../../../../entities/suppv/tipo-punto-distribucion';
import { TipoPuntoDistribucionService } from './tipo-punto-distribucion.service';

@Component({
  selector: 'app-tipo-punto-distribucion',
  templateUrl: './tipo-punto-distribucion.component.html',
  styles: []
})
export class TipoPuntoDistribucionComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  tipoPuntosDistribucion: TipoPuntoDistribucion[];
  tipoPuntoDistribucion: TipoPuntoDistribucion;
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

  constructor(private tipoPuntoDistribucionService: TipoPuntoDistribucionService, private ngModal: NgbModal
    , private activateRoute: ActivatedRoute) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'Tipo Punto de Distribución';
    this.buscar = '';
    this.getAllTipoPuntoDistribucion();
  }
  
  getAllTipoPuntoDistribucion() {
      this.tipoPuntoDistribucionService.getAllTipoPuntosDistribucion(this.pagina,this.buscar == '' ? '*' : this.buscar)
      .pipe(
        tap(response => {
          (response.content as TipoPuntoDistribucion[]).forEach(tipoPuntoDistribucion => {});
        })
      ).subscribe(response => {
        this.tipoPuntosDistribucion = response.content as TipoPuntoDistribucion[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }

  amTipoPuntoDistribucion (tipoPuntoDistribucion, am) {
    this.ngModal.open(am, this.modalOptions);
    if (tipoPuntoDistribucion !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.tipoPuntoDistribucion = tipoPuntoDistribucion;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.tipoPuntoDistribucion = new TipoPuntoDistribucion();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;
      this.tipoPuntoDistribucion.estado = true;
      this.tipoPuntoDistribucionService.createTipoPuntoDistribucion(this.tipoPuntoDistribucion)
      .subscribe((response) => {
        this.getAllTipoPuntoDistribucion();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.tipoPuntoDistribucion.descripcionTipoPuntoDistribucion}</b> : ${response.mensaje}`,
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
    this.tipoPuntoDistribucionService.updateTipoPuntoDistribucion(this.tipoPuntoDistribucion)
    .subscribe((response) => {
      this.close();
      this.getAllTipoPuntoDistribucion();
      swal.fire('Actualizacion', `<b>TipoPuntoDistribucion</b> : ${response.mensaje}`, 'success');
    });
  }

  deshabilitar(tipoPuntoDistribucion) {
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
        tipoPuntoDistribucion.estado = false;
        this.tipoPuntoDistribucionService.updateTipoPuntoDistribucion(tipoPuntoDistribucion)
        .subscribe((response) => {
          this.getAllTipoPuntoDistribucion();
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  habilitar(tipoPuntoDistribucion) {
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
        tipoPuntoDistribucion.estado = true;
        this.tipoPuntoDistribucionService.updateTipoPuntoDistribucion(tipoPuntoDistribucion)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllTipoPuntoDistribucion();
        })
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllTipoPuntoDistribucion();
  }

  close() {
    this.getAllTipoPuntoDistribucion();
    this.ngModal.dismissAll();
  }

}
