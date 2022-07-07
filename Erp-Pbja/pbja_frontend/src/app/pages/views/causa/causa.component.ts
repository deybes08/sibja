import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { Causa } from '../../../entities/causa.';
import { CausaService } from './causa.service';

@Component({
  selector: 'app-causa',
  templateUrl: './causa.component.html'
})
export class CausaComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  causas: Causa[];
  causa: Causa;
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

  constructor(private causaService: CausaService, private ngModal: NgbModal
    , private activateRoute: ActivatedRoute) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina causa';
    this.buscar = '';
    this.getAllCausa();
  }
  
  getAllCausa() {
      this.causaService.getAllCausas(this.pagina,this.buscar == '' ? '*' : this.buscar)
      .pipe(
        tap(response => {
          (response.content as Causa[]).forEach(causa => {});
        })
      ).subscribe(response => {
        this.causas = response.content as Causa[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }

  amCausa (causa, am) {
    this.ngModal.open(am, this.modalOptions);
    if (causa !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.causa = causa;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.causa = new Causa();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;

      this.causa.estado = true;
      this.causaService.createCausa(this.causa)
      .subscribe((response) => {
        this.getAllCausa();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.causa.descripcionCausa}</b> : ${response.mensaje}`,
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
    this.causaService.updateCausa(this.causa)
    .subscribe((response) => {
      this.close();
      this.getAllCausa();
      swal.fire('Actualizacion', `<b>Causa</b> : ${response.mensaje}`, 'success');
    });
  }

  deshabilitar(causa) {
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
        causa.estado = false;
        this.causaService.updateCausa(causa)
        .subscribe((response) => {
          this.getAllCausa();
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  habilitar(causa) {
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
        causa.estado = true;
        this.causaService.updateCausa(causa)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllCausa();
        })
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllCausa();
  }

  close() {
    this.getAllCausa();
    this.ngModal.dismissAll();
  }
}
