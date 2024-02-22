import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { ActividadService } from '../actividades/actividad.service';
import { Actividad } from '../../../../entities/brigadas/actividad';
import { ActividadBeneficiariaService } from './actividad_beneficiaria.service';
import { BeneficiarioService } from '../../suupv/beneficiario/beneficiario.service';
import { ActividadBeneficiariaDTO } from '../../../../entities/brigadas/actividadBeneficiariaDTO';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-actividades-beneficiarios',
  templateUrl: './actividades-beneficiarios.component.html',
  styleUrls: ['./actividades-beneficiarios.component.css']
})
export class ActividadesBeneficiariosComponent implements OnInit {

  actividad: Actividad = null;
  urlVolver: string = '/actividades';
  idActividad:number=Number(this.route.snapshot.paramMap.get("idActividad"));
  modalOptions: NgbModalOptions;
  modalOptionsMd: NgbModalOptions;
  beneficiariosDisponibles:any = [];
  beneficiariosAgregados:any = [];
  beneficiarioElegido:any = {};
  valorBusqueda:string = '';
  actividadBeneficiariaDTO: ActividadBeneficiariaDTO = new ActividadBeneficiariaDTO();

  carga: Boolean = false;

  constructor(
    private route: ActivatedRoute,
    private ngModal: NgbModal,
    private actividadService: ActividadService,
    private actividadBeneficiariaService: ActividadBeneficiariaService,
    private beneficiarioService:BeneficiarioService,
    private router: Router,
  ) { 
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "lg",
    };
    this.modalOptionsMd = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "md",
    };
  }

  ngOnInit() {
    this.obtenerActividad();
    this.obtenerBeneficiariosAgregados();
  }

  obtenerActividad(){
    this.actividadService.getActividadId(this.idActividad).subscribe((response) => {
      this.actividad = response;
      console.log('Actividad:', this.actividad);
    });
  }

  obtenerBeneficiariosAgregados(){ 
    this.actividadBeneficiariaService.getActividadBeneficiariaActividad(this.idActividad).subscribe((response) => {
      this.beneficiariosAgregados = response;
    });
  }  

  obtenerBeneficiariosDisponibles(valorBusqueda){
    if(valorBusqueda==''){
      this.beneficiariosDisponibles = [];
      Swal.fire('Atención!', 'Debe ingresar un número de documento para la busqueda', 'warning');
    } else {
      this.beneficiariosDisponibles = [];
      this.carga = true;
      this.beneficiarioService.findBeneficiarioDisponible(valorBusqueda).subscribe((response) => {
        this.beneficiariosDisponibles = response;
        this.carga = false;
      });
    }
  }  

  agregarBeneficiario(item){ 
    this.actividadBeneficiariaDTO.actividad = this.actividad;
    this.actividadBeneficiariaDTO.idPersona = item.idpersona;
    this.actividadBeneficiariaService.createActividadBeneficiaria(this.actividadBeneficiariaDTO).subscribe((response) => {
      
      if(response.status == 201) {
        this.obtenerBeneficiariosAgregados();
        this.valorBusqueda='';
        this.beneficiariosDisponibles=[];
        this.successAdd();
      } else if( response.status == 406) {
        Swal.fire('Alerta', response.mensaje, 'warning');
      } else {
        Swal.fire('Ocurrio un error', `<b>Contrato</b> : ${response.mensaje}`, 'error');
      }
    },(err) => {
      Swal.fire('Atención!', err.error.mensaje, 'warning');
    });
  }

  confirmarQuitarBeneficiario(quitarBeneficiario, item){ 
    this.beneficiarioElegido = item;
    this.ngModal.open(quitarBeneficiario, this.modalOptionsMd); 
  }

  procesarQuitarBeneficiario(){
    this.actividadBeneficiariaService.deleteActividadBeneficiaria(this.beneficiarioElegido.idActividadBeneficiaria).subscribe((response) => {
      this.obtenerBeneficiariosAgregados();
      this.close();
      this.successDelete();
    },(err) => {
      Swal.fire('Atención!', err.error.mensaje, 'warning');
    });
  }

  finishActivity(actividad) {
    Swal.fire({
      title: 'Estás seguro?',
      text: `Se finalizara la actividad.`,
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, Finalizar!'
    })
      .then((result) => {
        if (result.value) {
          this.actividadService.finishActivity(actividad)
            .subscribe((response) => {
              if(response.status==200){
                Swal.fire('Alerta', response.mensaje, 'warning');
              } else if(response.status == 201){
                this.router.navigate(['/actividades']);
                Swal.fire('Se finalizó la ACTIVIDAD!', `${response.mensaje}`, 'success');
              } else {
                Swal.fire('Ocurrio un error', `${response.mensaje}`, 'error');
              }
            });
        }
      });
  }

  close() {
    this.ngModal.dismissAll();
  }

  getCargarReporte(fPdf){
    this.ngModal.open(fPdf, this.modalOptions);
  }
  
  successAdd() {
    // Get the snackbar DIV
    var x = document.getElementById("snackbar");
  
    // Add the "show" class to DIV
    x.className = "show";
  
    // After 3 seconds, remove the show class from DIV
    setTimeout(function(){ x.className = x.className.replace("show", ""); }, 3000);
  }

  successDelete() {
    // Get the snackbar DIV
    var x = document.getElementById("snackbar1");
  
    // Add the "show" class to DIV
    x.className = "show";
  
    // After 3 seconds, remove the show class from DIV
    setTimeout(function(){ x.className = x.className.replace("show", ""); }, 3000);
  }

}
