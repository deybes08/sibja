import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Vacacion } from '../../../entities/vacacion';
import { VacacionService } from './vacacion.service';
import swal from 'sweetalert2';
import { LoginService } from '../login/login.service';
import { Empleado } from '../../../entities/empleado';
import { EmpleadoService } from '../empleado/empleado.service';
import { FilePersonal } from '../../../entities/filepersonal';

@Component({
  selector: 'app-vacacion',
  templateUrl: './vacacion.component.html'
})
export class VacacionComponent implements OnInit {

  tituloPanel: string = "VACACION";
  vacaciones: Vacacion[];
  vacacion: Vacacion;
  filePersonal: FilePersonal;
  empleado: Empleado;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  buscar: string;
  loading:boolean;
  estadoBoton: boolean;

  constructor(private vacacionService: VacacionService, private ngModal:NgbModal, private loginService: LoginService,
    private empleadoService: EmpleadoService) { 
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
    };
  }

  ngOnInit() {
    this.getAllVacacion();
    this.getEmpleado(this.loginService._usuario.persona.idpersona);
    this.estadoBoton = true;
  }

  getEmpleado(idpersona) {
    this.empleadoService.getEmpleado(idpersona).subscribe((response) => {
      this.empleado = response;
      this.vacacionService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
      });
    });
  }

  getAllVacacion() {
    this.vacacionService.getAllVacacion()
    .subscribe((response) => {
      this.vacaciones = response;
      this.total = this.vacaciones.length;
    });
  }

  amVacacion(vacacion, am){
    this.ngModal.open(am, this.modalOptions);    
    if (vacacion !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.vacacion = vacacion;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.vacacion = new Vacacion();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.vacacion.filePersonal = this.filePersonal;
      this.vacacion.saldoActual = 0;
      this.vacacion.saldoAnterior = 0;
      this.vacacion.estadoJustificacion = "Realizado";
      console.log(this.vacacion);
      this.vacacionService.createVacacion(this.vacacion)
      .subscribe((response) => {
        this.close();
        this.getAllVacacion();

        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>Vacación</b> : ${response.mensaje}`,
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
    this.vacacionService.updateVacacion(this.vacacion)
    .subscribe((response) => {
      this.close();
      this.getAllVacacion();
      swal.fire('Actualizacion', `<b>Vacación</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(vacacion) {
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
        this.vacacionService.deleteVacacion(vacacion)
        .subscribe((response) => {
          this.getAllVacacion();
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

}
