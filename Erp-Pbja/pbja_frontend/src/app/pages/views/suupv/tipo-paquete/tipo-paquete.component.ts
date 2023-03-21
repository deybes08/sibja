import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { TipoPaquete } from '../../../../entities/suppv/tipoPaquete';
import { TipoPaqueteService } from './tipo-paquete.service';

@Component({
  selector: 'app-tipo-paquete',
  templateUrl: './tipo-paquete.component.html'
})
export class TipoPaqueteComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  tipoPaquetes: TipoPaquete[];
  tipoPaquete: TipoPaquete;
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

  constructor(private tipoPaqueteService: TipoPaqueteService, private ngModal: NgbModal
    , private activateRoute: ActivatedRoute) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina tipo paquete';
    this.buscar = '';
    this.getAllTipoPaquete();
  }
  getAllTipoPaquete() {
      this.tipoPaqueteService.getAllTipoPaquetes(this.pagina,this.buscar == '' ? '*' : this.buscar)
      .pipe(
        tap(response => {
          (response.content as TipoPaquete[]).forEach(tipoPaquete => {});
        })
      ).subscribe(response => {
        this.tipoPaquetes = response.content as TipoPaquete[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }
  amTipoPaquete (tipoPaquete, am) {
    this.ngModal.open(am, this.modalOptions);
    if (tipoPaquete !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.tipoPaquete = tipoPaquete;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.tipoPaquete = new TipoPaquete();
      this.nuevo = true;
    }
  }


  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;
      this.tipoPaquete.estado = true;
      this.tipoPaqueteService.createTipoPaquete(this.tipoPaquete)
      .subscribe((response) => {
        this.getAllTipoPaquete();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.tipoPaquete.descripcionTipoPaquete}</b> : ${response.mensaje}`,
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
    this.tipoPaqueteService.updateTipoPaquete(this.tipoPaquete)
    .subscribe((response) => {
      this.close();
      this.getAllTipoPaquete();
      swal.fire('Actualizacion', `<b>Tipo Paquete</b> : ${response.mensaje}`, 'success');
    });
  }
  deshabilitar(tipoPaquete) {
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
        tipoPaquete.estado = false;
        this.tipoPaqueteService.updateTipoPaquete(tipoPaquete)
        .subscribe((response) => {
          this.getAllTipoPaquete();
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }
  habilitar(tipoPaquete) {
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
        tipoPaquete.estado = true;
        this.tipoPaqueteService.updateTipoPaquete(tipoPaquete)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllTipoPaquete();
        })
      }
    });
  }


  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllTipoPaquete();
  }
  close() {
    this.getAllTipoPaquete();
    this.ngModal.dismissAll();
  }
}
