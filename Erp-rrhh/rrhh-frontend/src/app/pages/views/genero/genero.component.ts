import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Genero } from '../../../entities/genero';
import { GeneroService } from './genero.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-genero',
  templateUrl: './genero.component.html'
})
export class GeneroComponent implements OnInit {

  tituloPanel: string = "GENEROS";
  generos: Genero[];
  genero: Genero;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  buscar:string;
  estadoBoton: boolean;

  constructor(private generoService: GeneroService, private ngModal:NgbModal) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
   }

  ngOnInit() {
    this.getAllGeneros();
    this.estadoBoton = true;
  }

  getAllGeneros() {
    this.generoService.getAllGenero()
    .subscribe((response) => {
      this.generos = response;
      this.total = this.generos.length;
    });
  }

  amGenero(genero, am){
    this.ngModal.open(am, this.modalOptions);    
    if (genero !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.genero = genero;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.genero = new Genero();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.generoService.createGenero(this.genero)
      .subscribe((response) => {
        this.close();
        this.getAllGeneros();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.genero.descripcion}</b> : ${response.mensaje}`,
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
    this.generoService.updateGenero(this.genero)
    .subscribe((response) => {
      this.close();
      this.getAllGeneros();
      swal.fire('Actualizacion', `<b>${response.genero.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(genero) {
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
        this.generoService.deleteGenero(genero)
        .subscribe((response) => {
          this.getAllGeneros();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
