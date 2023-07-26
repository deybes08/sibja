import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';

@Component({
  selector: 'app-actividades-beneficiarios',
  templateUrl: './actividades-beneficiarios.component.html',
  styleUrls: ['./actividades-beneficiarios.component.css']
})
export class ActividadesBeneficiariosComponent implements OnInit {

  actividad: any={};
  urlVolver: string = '/actividades';
  idPersona:number=Number(this.route.snapshot.paramMap.get("idpersona"));
  modalOptions: NgbModalOptions;
  beneficiariosDisponibles:any = [];
  beneficiariosAgregados:any = [];
  valorBusqueda:string = '';

  constructor(
    private route: ActivatedRoute,
    private ngModal: NgbModal,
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
    this.actividad = {idActividad: 1, tipo: 'BRIGADA', departamento:'ORURO', municipio:'CARACOLLO', lugar: 'COLISEO AA', desde:'21-08-2023', hasta: '22-08-2023', observacion:'Una observación', totalBeneficiarios:20, estadoActividad:'PENDIENTE'};
  }  

  obtenerBeneficiariosAgregados(){
    this.beneficiariosAgregados = [
      {idPersona: 1, nombres: 'JUANA PEREZ', nroDocumento: '2342342'},
      {idPersona: 2, nombres: 'LUISA FLORES', nroDocumento: '3453451'},
    ];
  }  

  obtenerBeneficiariosDisponibles(valorBusqueda){
    this.beneficiariosDisponibles = [
      {idPersona: 1, nombres: 'JAQUELINE NUÑEZ', nroDocumento: '5556777'}
    ];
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
