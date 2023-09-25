import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { ActividadService } from '../actividades/actividad.service';
import { Actividad } from '../../../../entities/brigadas/actividad';
import { ActividadBeneficiariaService } from './actividad_beneficiaria.service';
import { BeneficiarioService } from '../../suupv/beneficiario/beneficiario.service';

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
  beneficiariosDisponibles:any = [];
  beneficiariosAgregados:any = [];
  valorBusqueda:string = '';

  constructor(
    private route: ActivatedRoute,
    private ngModal: NgbModal,
    private actividadService: ActividadService,
    private actividadBeneficiariaService: ActividadBeneficiariaService,
    private beneficiarioService:BeneficiarioService
  ) { 
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "lg",
    };
  }

  ngOnInit() {
    this.obtenerActividad();
    this.obtenerBeneficiariosAgregados();
  }

  obtenerActividad(){
    console.log(this.idActividad);
    this.actividadService.getActividadId(this.idActividad).subscribe((response) => {
      this.actividad = response;
    });
  }

  obtenerBeneficiariosAgregados(){ 
    this.actividadBeneficiariaService.getActividadBeneficiariaActividad(this.idActividad).subscribe((response) => {
      this.beneficiariosAgregados = response;
    });
  }  

  obtenerBeneficiariosDisponibles(valorBusqueda){
    this.beneficiarioService.findBeneficiarioDisponible(valorBusqueda).subscribe((response) => {
      this.beneficiariosDisponibles = response;
    });
  }  

  agregarBeneficiario(){ 

  }

  quitarBeneficiario(){

  }

  finalizar(fPdf, actividad){
    this.ngModal.open(fPdf, this.modalOptions);
  }

  close() {
    this.ngModal.dismissAll();
  }

  getCargarReporte(mPdf){
    this.ngModal.open(mPdf, this.modalOptions);
  }

}
