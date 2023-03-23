import { Parentesco } from '../../../../entities/bja/parentesco';
import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { ParentescoService } from './parentesco.service';

@Component({
  selector: 'app-parentesco',
  templateUrl: './parentesco.component.html',
  styles: []
})
export class ParentescoComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  parentescos: Parentesco[];
  parentesco: Parentesco;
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

  constructor(private parentescoService: ParentescoService, private ngModal: NgbModal
    , private activateRoute: ActivatedRoute) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina Parentesco';
    this.buscar = '';

    this.getAllParentesco();
  }
  getAllParentesco() {
    this.parentescoService.getAllParentescos(this.pagina,this.buscar == '' ? '*' : this.buscar)
    .pipe(
      tap(response => {
        (response.content as Parentesco[]).forEach(parentesco => {});
      })
    ).subscribe(response => {
      this.parentescos = response.content as Parentesco[];
      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
}
  amParentesco (parentesco, am) {
    this.ngModal.open(am, this.modalOptions);
    if (parentesco !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.parentesco = parentesco;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.parentesco = new Parentesco();
      this.nuevo = true;
    }
  }


  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;
      this.parentesco.estado = true;
      this.parentescoService.createParentesco(this.parentesco)
      .subscribe((response) => {
        this.getAllParentesco();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.parentesco.descripcionParentesco}</b> : ${response.mensaje}`,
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
    this.parentescoService.updateParentesco(this.parentesco)
    .subscribe((response) => {
      this.close();
      this.getAllParentesco();
      swal.fire('Actualizacion', `<b>Parentesco</b> : ${response.mensaje}`, 'success');
    });
  }
  deshabilitar(parentesco) {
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
        parentesco.estado = false;
        this.parentescoService.updateParentesco(parentesco)
        .subscribe((response) => {
          this.getAllParentesco();
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }
  habilitar(parentesco) {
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
        parentesco.estado = true;
        this.parentescoService.updateParentesco(parentesco)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllParentesco();
        })
      }
    });
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllParentesco();
  }
  close() {
    this.getAllParentesco();
    this.ngModal.dismissAll();
  }
}
