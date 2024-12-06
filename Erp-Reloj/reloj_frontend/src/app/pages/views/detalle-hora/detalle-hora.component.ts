import { Component, OnInit } from '@angular/core';
import { HoraIngreso } from '../../../entities/HoraIngreso';
import { HoraIngresoService } from '../hora-ingreso/hora-ingreso.service';
import { DetalleHoraService } from './detalle-hora.service';
import { DetalleHora } from '../../../entities/DetalleHora';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import swal from 'sweetalert2';

@Component({
  selector: 'app-detalle-hora',
  templateUrl: './detalle-hora.component.html',
  styleUrls: ['./detalle-hora.component.css']
})
export class DetalleHoraComponent implements OnInit {

  tituloPanel: string = 'Detalle de horas';
  tipoHorarios: HoraIngreso[];
  detallesHoras: DetalleHora[];
  detalleHora: DetalleHora;
  tipoHorario: HoraIngreso;
  titulo: String;
  nuevo: Boolean;
  modalOptions: NgbModalOptions;
  estadoBoton: boolean;

  constructor(
    private horaIngresoService: HoraIngresoService,
    private detalleHoraService: DetalleHoraService,
    private ngModal:NgbModal
  ) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg'
    };
  }

  ngOnInit() {
    this.getAllTipoHorariosActivos();
    this.estadoBoton = true;
  }

  getAllTipoHorariosActivos() {
    this.horaIngresoService.getAllHoraIngreso()
    .subscribe((response) => {
      this.tipoHorarios = response;
    });
  }

  getAllDetalleHoraByHoraIngreso() {
    this.detalleHoraService.getAllDetalleHoraByHoraIngreso(this.tipoHorario.idHorarioIngreso)
    .subscribe((response) => {
      this.detallesHoras = response;
    });
  }

  amDetalleHora(detalleHora, am){
    this.ngModal.open(am, this.modalOptions);
    if (detalleHora !== undefined) {
      this.titulo = 'Editar Género';
      this.detalleHora = detalleHora;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Género';
      this.detalleHora = new DetalleHora();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.detalleHora.horaIngreso = this.tipoHorario;
      this.detalleHoraService.createDetalleHora(this.detalleHora)
      .subscribe((response) => {
        this.close();
        this.getAllDetalleHoraByHoraIngreso();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `${response.mensaje}`,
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
    this.detalleHoraService.updateDetalleHora(this.detalleHora)
    .subscribe((response) => {
      this.close();
      this.getAllDetalleHoraByHoraIngreso();
      swal.fire('Actualizacion: ', `${response.mensaje}`, 'success');
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
