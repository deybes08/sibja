import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Gestion } from '../../../entities/gestion';
import { GestionService } from './gestion.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-gestion',
  templateUrl: './gestion.component.html'
})
export class GestionComponent implements OnInit {

  tituloPanel: string = "GESTIONES";
  gestiones: Gestion[];
  gestion: Gestion;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  buscar:string;
  estadoBoton: boolean;
  estadoGestion: string;

  constructor(private gestionService: GestionService, private ngModal:NgbModal) { }

  ngOnInit() {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
    
    this.estadoBoton = true;
    this.getAllGestion();
  }

  getAllGestion() {
    this.gestionService.getAllGestion()
    .subscribe((response) => {
      this.gestiones = response;
      this.total = this.gestiones.length;
    });
  }

  amGestion(gestion, am){
    this.ngModal.open(am, this.modalOptions);    
    if (gestion !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.gestion = gestion;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.gestion = new Gestion();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.estadoBoton = false;
      this.gestion.estado = 'BORRADOR';
      this.gestionService.createGestion(this.gestion)
      .subscribe((response) => {
        this.close();
        this.getAllGestion();
        
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.gestion.gestion}</b> : ${response.mensaje}`,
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
    this.gestion.estado = this.estadoGestion;
    this.gestionService.updateGestion(this.gestion)
    .subscribe((response) => {
      this.close();
      this.getAllGestion();
      swal.fire('Actualizacion', `<b>${response.gestion.gestion}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(gestion) {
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
        this.gestionService.deleteGestion(gestion)
        .subscribe((response) => {
          this.getAllGestion();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }


  aprobarGestion(gestion) {
    this.gestion = gestion;
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, aprobar Gestión!'
    })
    .then((result) => {
      if (result.value) {
        this.gestion.estado = "APROBADO";
        this.gestionService.updateGestion(this.gestion)
        .subscribe((response) => {
          this.getAllGestion();
          swal.fire('Aprobado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  ponerVigenteVigencia(gestion) {
    this.gestion = gestion;
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, poner en Vigencia la Gestión!'
    })
    .then((result) => {
      if (result.value) {
        this.gestionService.getGestion()
        .subscribe((response) => {
          if(response){
            swal.fire('Operación no válida!', `Ya existe una Gestión Vigente`, 'info');
          }else{
            this.gestion.estado = "VIGENTE";
            this.gestionService.updateGestion(gestion)
            .subscribe((response) => {
              this.getAllGestion();
              swal.fire('Gestión Vigente!', `${response.mensaje}`, 'success');
            });
          }
        });
        
      }
    });
  }

  cerrarGestion(gestion) {
    this.gestion = gestion;
    swal.fire({
      title: 'Estás seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, cerrar la Gestión!'
    })
    .then((result) => {
      if (result.value) {
        this.gestion.estado = "CERRADO";
        this.gestionService.updateGestion(gestion)
        .subscribe((response) => {
          this.getAllGestion();
          swal.fire('Gestión Cerrado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
