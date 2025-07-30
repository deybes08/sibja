import { Component, OnInit } from '@angular/core';
import { PersonnelEmployee } from '../../../entities/PersonnelEmployee';
import { PersonnelEmployeeService } from '../personnel-employee/personnel-employee.service';
import { AsignacionHorasService } from './asignacion-horas.service';
import { AsignacionHora } from '../../../entities/AsignacionHora';
import { HoraIngreso } from '../../../entities/HoraIngreso';
import { HoraIngresoService } from '../hora-ingreso/hora-ingreso.service';
import swal from 'sweetalert2';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';

@Component({
  selector: 'app-asignacion-horas',
  templateUrl: './asignacion-horas.component.html',
  styleUrls: ['./asignacion-horas.component.css']
})
export class AsignacionHorasComponent implements OnInit {

  idBiometrico: number;
  personas: PersonnelEmployee[];
  pesona: PersonnelEmployee;
  asignaciones: AsignacionHora[];
  asignacion: AsignacionHora = new AsignacionHora();
  estadoBoton: boolean;
  tituloPanel: string = 'Asignación de horas';
  tipoHorario: HoraIngreso;
  fechaInicio: Date;
  fechaFin: Date;
  titulo: String;
  nuevo: Boolean;

  modalOptions: NgbModalOptions;

  tipoHorarios: HoraIngreso[];

  constructor(
    private personnelEmployeeService: PersonnelEmployeeService,
    private asignacionHorasService: AsignacionHorasService,
    private horaIngresoService: HoraIngresoService,
    private ngModal:NgbModal
  ) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
    };
  }

  ngOnInit() {
    this.getAllTipoHorariosActivos();
    this.estadoBoton = true;
  }

  cargarDetalle() {
    this.getAllPersonnelByBiometricos();
    this.getAllPersonnelAsignadosByBiometricos();
  }

  getAllPersonnelByBiometricos() {
    this.personnelEmployeeService.getAllPersonnelEmployeeByBiometrico(this.idBiometrico)
    .subscribe((response) => {
      this.personas = response;
    });
  }

  getAllPersonnelAsignadosByBiometricos() {
    this.asignacionHorasService.getAllAsignacionHoraByBiometrico(this.idBiometrico)
    .subscribe((response) => {
      this.asignaciones = response;
    });
  }

  getAllTipoHorariosActivos() {
    this.horaIngresoService.getAllHoraIngreso()
    .subscribe((response) => {
      this.tipoHorarios = response;
    });
  }

  create(persona): void {
    if (this.estadoBoton == true){

      if(this.tipoHorario == null || this.tipoHorario == undefined) {
        swal.fire('Alerta!', 'Debe seleccionar el tipo de horario a asignar', 'warning');
      }

      if(this.fechaInicio == null || this.fechaInicio == undefined) {
        swal.fire('Alerta!', 'Debe ingregar la fecha inicio', 'warning');
      }

      if(this.fechaFin == null || this.fechaFin == undefined) {
        swal.fire('Alerta!', 'Debe ingresar la fecha fin', 'warning');
      }

      if((this.tipoHorario != null || this.tipoHorario!=undefined) && (this.fechaInicio != null || this.fechaInicio!=undefined) && (this.fechaFin != null || this.fechaFin!=undefined)){
        this.asignacion.horaIngreso = this.tipoHorario;
        this.asignacion.fechaInicio = this.fechaInicio;
        this.asignacion.fechaFin = this.fechaFin;
        this.asignacion.personnelEmployee = persona;

        if(this.idBiometrico==1) {
          this.asignacionHorasService.createAsignacionHoraNacionalLaPaz(this.asignacion)
          .subscribe((response) => {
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
                this.getAllPersonnelAsignadosByBiometricos();
                this.getAllPersonnelByBiometricos();
              }
            });
          });
        }

        if(this.idBiometrico==2) {
          this.asignacionHorasService.createAsignacionHoraSucrePotosi(this.asignacion)
          .subscribe((response) => {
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
                this.getAllPersonnelAsignadosByBiometricos();
                this.getAllPersonnelByBiometricos();
              }
            });
          });
        }

        if(this.idBiometrico==3) {
          this.asignacionHorasService.createAsignacionHoraSantaCruzPando(this.asignacion)
          .subscribe((response) => {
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
                this.getAllPersonnelAsignadosByBiometricos();
                this.getAllPersonnelByBiometricos();
              }
            });
          });
        }

        if(this.idBiometrico==4) {
          this.asignacionHorasService.createAsignacionHoraCochabambaBeni(this.asignacion)
          .subscribe((response) => {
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
                this.getAllPersonnelAsignadosByBiometricos();
                this.getAllPersonnelByBiometricos();
              }
            });
          });
        }

        if(this.idBiometrico==5) {
          this.asignacionHorasService.createAsignacionHoraTarijaOruro(this.asignacion)
          .subscribe((response) => {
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
                this.getAllPersonnelAsignadosByBiometricos();
                this.getAllPersonnelByBiometricos();
              }
            });
          });
        }

      }
    }
  }

  editarAsignacion(asignacion, edit){
    this.ngModal.open(edit, this.modalOptions);
    this.titulo = 'Editar asignación';
    this.asignacion = asignacion;
    this.nuevo = false;
  }

  update(): void {
    if(this.idBiometrico == 1) {
      this.asignacionHorasService.updateAsignacionHoraNacionalLaPaz(this.asignacion)
      .subscribe((response) => {
        this.close();
        this.getAllPersonnelAsignadosByBiometricos();
        swal.fire('Actualizacion: ', `${response.mensaje}`, 'success');
      });
    }
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
