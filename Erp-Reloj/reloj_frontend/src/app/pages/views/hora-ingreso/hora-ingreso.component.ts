import { Component, OnInit } from '@angular/core';
import { HoraIngreso } from '../../../entities/HoraIngreso';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { HoraIngresoService } from './hora-ingreso.service';
import swal from 'sweetalert2';

@Component({
  selector: 'app-hora-ingreso',
  templateUrl: './hora-ingreso.component.html',
  styleUrls: ['./hora-ingreso.component.css']
})
export class HoraIngresoComponent implements OnInit {

  tituloPanel: string = 'Tipo de Horarios';
  tipoHorarios: HoraIngreso[];
  tipoHorario: HoraIngreso;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  buscar:string;
  estadoBoton: boolean;

  constructor(
    private horaIngresoService: HoraIngresoService, 
    private ngModal:NgbModal
  ) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false
    };
  }

  ngOnInit() {
    this.getAllTipoHorarios();
    this.estadoBoton = true;
  }

  getAllTipoHorarios() {
    this.horaIngresoService.getAllHoraIngreso()
    .subscribe((response) => {
      this.tipoHorarios = response;
      this.total = this.tipoHorarios.length;
    });
  }

  amTipoHorario(tipoHorario, am){
    this.ngModal.open(am, this.modalOptions);
    if (tipoHorario !== undefined) {
      this.titulo = 'Editar Género';
      this.tipoHorario = tipoHorario;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Género';
      this.tipoHorario = new HoraIngreso();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.horaIngresoService.createHoraIngreso(this.tipoHorario)
      .subscribe((response) => {
        this.close();
        this.getAllTipoHorarios();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>${response.tipoHorario.descripcion}</b> : ${response.mensaje}`,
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
    this.horaIngresoService.updateHoraIngreso(this.tipoHorario)
    .subscribe((response) => {
      this.close();
      this.getAllTipoHorarios();
      swal.fire('Actualizacion', `<b>${response.horaIngreso.descripcion}</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(horaIngreso) {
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
        this.horaIngresoService.deleteHoraIngreso(horaIngreso)
        .subscribe((response) => {
          this.getAllTipoHorarios();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
