import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { ComisionEstudio } from '../../../entities/comisionestudio';
import { Empleado } from '../../../entities/empleado';
import { FilePersonal } from '../../../entities/filepersonal';
import { EmpleadoService } from '../empleado/empleado.service';
import { LoginService } from '../login/login.service';
import { VacacionService } from '../vacacion/vacacion.service';
import { ComisionestudioService } from './comisionestudio.service';
import swal from 'sweetalert2';
import { tap } from 'rxjs/operators';
import { ActivatedRoute } from '@angular/router';
import { FormControl } from '@angular/forms';

@Component({
  selector: 'app-comisionestudio',
  templateUrl: './comisionestudio.component.html'
})
export class ComisionestudioComponent implements OnInit {

  tituloPanel: string = "COMISION ESTUDIO";
  comisionEstudios: ComisionEstudio[];
  comisionEstudio: ComisionEstudio;
  filePersonal: FilePersonal;
  empleado: Empleado;
  total: number;
  modalOptions: NgbModalOptions;
  titulo: String;
  nuevo: Boolean;
  loading: Boolean;
  buscar:string;
  estadoBoton: boolean;
  startDate   = new FormControl(new Date());
  endDate     = new FormControl(new Date());

  constructor(private comisionEstudioService: ComisionestudioService, private ngModal:NgbModal, private loginService: LoginService,
    private empleadoService: EmpleadoService, private vacacionService: VacacionService, private activateRoute: ActivatedRoute) { 
      this.modalOptions= {
        backdrop: 'static',
        backdropClass: 'customBackdrop',      
        keyboard: false
      };
    }

  ngOnInit() {
    this.loading = false;
    this.getEmpleado(this.loginService._usuario.persona.idpersona);
    this.estadoBoton = true;
  }

  getComisionEstudioByFilePersonal() {
    this.loading=true;
    this.activateRoute.paramMap.subscribe ( params => {
      //let page = +params.get('page');

      /*if (!page) {
        page = 0;
      }*/

      let page = 0;

      this.comisionEstudioService.getAllComisionEstudioByFilePersonal(page, this.filePersonal.idFilePersonal)
      .pipe(
        tap(response => {
          (response.content as ComisionEstudio[]).forEach(marcado => {});
        })
      ).subscribe(response => {
        this.comisionEstudios = response.content as ComisionEstudio[];
        this.total = this.comisionEstudios.length;
        this.loading=false;
      });
    });
  }

  getEmpleado(idpersona) {
    this.empleadoService.getEmpleado(idpersona).subscribe((response) => {
      this.empleado = response;
      this.vacacionService.getFilePersonal(this.empleado).subscribe((filepersonal) => {
        this.filePersonal = filepersonal;
        this.getComisionEstudioByFilePersonal();
      });
    });
  }

  amComisionEstudio(comisionEstudio, am){
    this.ngModal.open(am, this.modalOptions);    
    if (comisionEstudio !== undefined) {      
      this.titulo = 'Edicion de Registro';
      this.comisionEstudio = comisionEstudio;
      this.nuevo = false;
    } else {
      this.titulo = 'Nuevo Registro';
      this.comisionEstudio = new ComisionEstudio();
      this.nuevo = true;
    }
  }

  create(): void {
    if ( this.estadoBoton == true){
      this.comisionEstudio.filePersonal = this.filePersonal;
      this.comisionEstudio.estadoJustificacion = "Solicitado";
      console.log(this.comisionEstudio);
      this.comisionEstudioService.createComisionEstudio(this.comisionEstudio)
      .subscribe((response) => {
        this.close();
        swal.fire({
          title: 'Nuevo Registro',
          html:
          `<b>Comision Estudio</b> : ${response.mensaje}`,
          icon: 'success',
          confirmButtonColor: '#3085d6',
          confirmButtonText: 'Si'
        })
        .then((result) => {
          if (result.value) {
            this.estadoBoton = true;
          }
        });
        this.getComisionEstudioByFilePersonal();
      });
    }
    
  }

  update(): void {
    this.comisionEstudioService.updateComisionEstudio(this.comisionEstudio)
    .subscribe((response) => {
      this.close();
      swal.fire('Actualizacion', `<b>Vacación</b> : ${response.mensaje}`, 'success');
    });
  }

  delete(comisionEstudio) {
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
        this.comisionEstudioService.deleteComisionEstudio(comisionEstudio)
        .subscribe((response) => {
          swal.fire('Eliminado!', `${response.mensaje}`, 'success');
        });
      }
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
