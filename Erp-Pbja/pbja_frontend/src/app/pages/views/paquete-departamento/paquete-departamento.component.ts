import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import swal from 'sweetalert2';
import { Departamento } from '../../../entities/departamento';
import { PaqueteDepartamento } from '../../../entities/paqueteDepartamento';
import { DepartamentoService } from '../departamento/departamento.service';
import { PaqueteDepartamentoService } from './paquete-departamento.service';

@Component({
  selector: 'app-paquete-departamento',
  templateUrl: './paquete-departamento.component.html',
  styles: []
})
export class PaqueteDepartamentoComponent implements OnInit {

  tituloPanel: string;
  total: number = 0;
  paqueteDepartamentos: PaqueteDepartamento[];
  paqueteDepartamento: PaqueteDepartamento;
  nuevo: boolean;
  titulomodal: string;
  modalOptions: NgbModalOptions;
  estadoBoton: boolean = true;

  departamentos: Departamento[];
  departamento: Departamento;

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

  constructor(private paqueteDepartamentoService: PaqueteDepartamentoService, private ngModal: NgbModal
    , private activateRoute: ActivatedRoute
    , private departamentoService: DepartamentoService) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.tituloPanel = 'pagina paquete departamento';
    this.buscar = '';

    this.getAllDepartamentosActivos();
    //this.getAllPaqueteDepartamento();
  }
  getAllPaqueteDepartamento() {
      this.paqueteDepartamentoService.getAllPaqueteDepartamentos(this.pagina,this.buscar == '' ? '*' : this.buscar)
      .pipe(
        tap(response => {
          (response.content as PaqueteDepartamento[]).forEach(paqueteDepartamento => {});
        })
      ).subscribe(response => {
        this.paqueteDepartamentos = response.content as PaqueteDepartamento[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
      });
  }
  amPaqueteDepartamento (paqueteDepartamento, am) {
    this.ngModal.open(am, this.modalOptions);
    if (paqueteDepartamento !== undefined) {
      this.titulomodal = 'Edición De Registro';
      this.paqueteDepartamento = paqueteDepartamento;
      this.nuevo = false;
    } else {
      this.titulomodal = 'Nuevo Registro';
      this.paqueteDepartamento = new PaqueteDepartamento();
      this.nuevo = true;
    }
  }


  create(): void {
    if ( this.estadoBoton ) {
      this.estadoBoton = false;
      this.paqueteDepartamento.estado = true;
      this.paqueteDepartamentoService.createPaqueteDepartamento(this.paqueteDepartamento)
      .subscribe((response) => {
        this.getAllPaqueteDepartamento();
        this.close();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.paqueteDepartamento.estado}</b> : ${response.mensaje}`,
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
    this.paqueteDepartamentoService.updatePaqueteDepartamento(this.paqueteDepartamento)
    .subscribe((response) => {
      this.close();
      this.getAllPaqueteDepartamento();
      swal.fire('Actualizacion', `<b>Paquete Departamento</b> : ${response.mensaje}`, 'success');
    });
  }
  deshabilitar(paqueteDepartamento) {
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
        paqueteDepartamento.estado = false;
        this.paqueteDepartamentoService.updatePaqueteDepartamento(paqueteDepartamento)
        .subscribe((response) => {
          this.getAllPaqueteDepartamento();
          swal.fire('Deshabilitado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }
  habilitar(paqueteDepartamento) {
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
        paqueteDepartamento.estado = true;
        this.paqueteDepartamentoService.updatePaqueteDepartamento(paqueteDepartamento)
        .subscribe((response) => {
          swal.fire('Habilitado!', `${response.mensaje}`, 'success')
          this.getAllPaqueteDepartamento();
        })
      }
    });
  }

  getAllDepartamentosActivos() {
    this.departamentoService.getAllDepartamentosActivos()
    .subscribe((response) => {
      this.departamentos = response;
    });
  }
  getAllListaPaqueteDepartamentoPorDepartamento(departamento) {
    console.log('entro...............');
    console.log(departamento);
    this.paqueteDepartamentoService.getAllListaPaqueteDepartamentoPorDepartamento(departamento)
    .subscribe((response) => {
      this.paqueteDepartamentos = response;
      this.total = this.paqueteDepartamentos.length;
    });
  }


  cambioPagina(event) {
    this.pagina = event-1;
    this.getAllPaqueteDepartamento();
  }
  close() {
    this.getAllPaqueteDepartamento();
    this.ngModal.dismissAll();
  }

}
