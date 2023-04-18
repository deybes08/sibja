import { Component, OnInit } from '@angular/core';
import { Entidad } from '../../../entities/entidad';
import { EntidadService } from './entidad.service';
import { NgbModalOptions, NgbModal } from '@ng-bootstrap/ng-bootstrap';
import { ActivatedRoute } from '@angular/router';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-entidad',
  templateUrl: './entidad.component.html'
})
export class EntidadComponent implements OnInit {

  entidades: Entidad[];
  entidad: Entidad;
  total: number;
  modalOptions:NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  tituloPanel: String = "ENTIDADES";
  estadoBoton: boolean;
  
  /*******Para paginador*******/
  buscar:any;
  paginas: number[];
  botonActivoPaginador:number = 0;
  parametrosBusqueda:object = {};
  /****************************/  

  constructor(private entidadService: EntidadService, private ngModal:NgbModal, private activateRoute: ActivatedRoute) { 
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
  }

  ngOnInit() {
    this.getAllEntidad();
    this.estadoBoton = true;
  }

  getAllEntidad() {
    this.entidadService.getAllEntidad()
    .subscribe((response) => {
      this.entidades = response;
      this.total = this.entidades.length;
    });
  }

  amEntidad(dentidad, amentidad){    
    this.ngModal.open(amentidad, this.modalOptions);
    if (dentidad !== undefined) {
      this.titulo = 'Edicion de la Entidad';
      this.entidad = dentidad;
      this.nuevo = false;           
    } else {
      this.titulo = 'Nueva Entidad';
      this.entidad = new Entidad();
      this.nuevo = true;      
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;        
      this.entidadService.createEntidad(this.entidad)
      .subscribe((response) => { 
        this.close();     
        this.getAllEntidad();  

        Swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.Entidad.descripcion}</b>: Se ha creado correctamente en la Base de Datos`,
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
    this.entidadService.updateEntidad(this.entidad)
    .subscribe((response) => {
      this.ngModal.dismissAll();
      this.getAllEntidad();
      Swal.fire(`Actualizacion`, `<b>${response.Entidad.descripcion}</b> : ${response.mensaje}`, 'success');

    })
  } 

  delete(entidad) {
    Swal.fire({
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
        entidad.estadoRegistro = false;
        this.entidadService.deleteEntidad(entidad)
        .subscribe((response) => {
          this.getAllEntidad();
          Swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

}
