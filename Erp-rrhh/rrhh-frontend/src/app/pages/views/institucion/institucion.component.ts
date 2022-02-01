import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Institucion } from '../../../entities/institucion';
import { InstitucionService } from './institucion.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-institucion',
  templateUrl: './institucion.component.html'
})
export class InstitucionComponent implements OnInit {

  tituloPanel: string = "INSTITUCIONES";
  instituciones: Institucion[];
  institucion: Institucion;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  estadoBoton: boolean;

  constructor(private institucionService: InstitucionService, private ngModal:NgbModal) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
   }

  ngOnInit() {
    this.estadoBoton = true;
    this.getAllInstituciones();
  }

  getAllInstituciones() {
    this.institucionService.getAllInstitucion()
    .subscribe((response) => {
      this.instituciones = response;
      this.total = this.instituciones.length;
    });
  }

  amInstitucion(institucion, am){
    this.ngModal.open(am, this.modalOptions);    
    if (institucion !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.institucion = institucion;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.institucion = new Institucion();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.institucionService.createInstitucion(this.institucion)
      .subscribe((response) => {
        this.close();
        this.getAllInstituciones();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.institucion.institucion}</b> : ${response.mensaje}`,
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
    this.institucionService.updateInstucion(this.institucion)
    .subscribe((response) => {
      this.close();
      this.getAllInstituciones();
      swal.fire('Actualizacion', `<b>${response.institucion.institucion}</b> : ${response.mensaje}`, 'success');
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
        this.institucionService.deleteInstitucion(this.institucion)
        .subscribe((response) => {
          this.getAllInstituciones();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
