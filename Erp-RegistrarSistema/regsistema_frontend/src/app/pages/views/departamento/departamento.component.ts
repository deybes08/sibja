import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Departamento } from '../../../entities/deparatmento';
import { DepartamentoService } from './departamento.service';
import swal from 'sweetalert2';
import { tap } from 'rxjs/operators';

@Component({
  selector: 'app-departamento',
  templateUrl: './departamento.component.html'
})
export class DepartamentoComponent implements OnInit {

  tituloPanel: String = 'DEPARTAMENTOS DE BOLIVIA';
  departamentos: Departamento[];
  departamento: Departamento;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  buscar:string;
  estadoBoton: boolean;

  constructor(private departamentoService: DepartamentoService, private ngModal:NgbModal) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
   }

  ngOnInit() {
    this.estadoBoton = true;
    this.getAllDepartamentos();
  }

  getBuscarDepartamento(descripcion) {

      if (descripcion == null || descripcion === '' || descripcion === undefined) {
        descripcion = '*';
      }

      this.departamentoService.getBuscarDepartamento(descripcion)
      .subscribe(response => {
        this.departamentos = response;
        this.total = this.departamentos.length;
      });
  }

  getAllDepartamentos() {
    this.departamentoService.getAllDepartamentos()
    .subscribe((response) => {
      this.departamentos = response;
      if( this.departamentos.length > 0 )
      this.total = this.departamentos.length;
    });
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.departamento.estado = true;
      this.departamentoService.createDepartamento(this.departamento)
      .subscribe((response) => {
        this.close();
        this.getAllDepartamentos();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.departamento.descripcion}</b> : ${response.mensaje}`,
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
    this.departamentoService.updateDepartamento(this.departamento)
    .subscribe((response) => {
      this.close();
      this.getAllDepartamentos();
      swal.fire('Actualizacion', `<b>${response.departamento.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(departamento) {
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
        this.departamentoService.deleteDepartamento(departamento.idDepartamento)
        .subscribe((response) => {
          this.getAllDepartamentos();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  amDepartamento(departamento, am){
    this.ngModal.open(am, this.modalOptions);    
    if (departamento !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.departamento = departamento;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.departamento = new Departamento();
      this.nuevo = true;
    }
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
