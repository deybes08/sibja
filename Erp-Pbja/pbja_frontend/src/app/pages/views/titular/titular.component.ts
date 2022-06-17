import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Console } from 'console';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { Persona } from '../../../entities/persona';
import { Titular } from '../../../entities/titular';
import { TitularService } from './titular.service';

@Component({
  selector: 'app-titular',
  templateUrl: './titular.component.html',
  styles: []
})
export class TitularComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  titulares: Titular[];
  titular: Titular;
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

  constructor(private titularService: TitularService, private ngModal: NgbModal
    , private activateRoute: ActivatedRoute) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina titular';
    this.buscar = '';
    this.getAllTitular();
  }
  getAllTitular() {
      this.titularService.getAllTitulares(this.pagina,this.buscar == '' ? '*' : this.buscar)
      .pipe(
        tap(response => {
          (response.content as Titular[]).forEach(titular => {});
        })
      ).subscribe(response => {
        this.titulares = response.content as Titular[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }
  amTitular (titular, am) {
    this.ngModal.open(am, this.modalOptions);
    if (titular !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.titular = titular;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.titular = new Titular();
      this.titular.persona = new Persona();
      this.nuevo = true;
    }
  }


  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;
      console.log('entro.............');
      console.log(this.titular);
      //this.titular.estado = true;
      this.titularService.createTitular(this.titular)
      .subscribe((response) => {
        this.getAllTitular();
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
    this.titularService.updateTitular(this.titular)
    .subscribe((response) => {
      this.close();
      this.getAllTitular();
      swal.fire('Actualizacion', `<b>Titular</b> : ${response.mensaje}`, 'success');
    });
  }
  deshabilitar(titular) {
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
        titular.estado = false;
        this.titularService.updateTitular(titular)
        .subscribe((response) => {
          this.getAllTitular();
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }
  habilitar(titular) {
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
        //titular.estado = true;
        this.titularService.updateTitular(titular)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllTitular();
        })
      }
    });
  }


  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllTitular();
  }
  close() {
    this.getAllTitular();
    this.ngModal.dismissAll();
  }
}
