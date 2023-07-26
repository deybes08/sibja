import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';

@Component({
  selector: 'app-actividades',
  templateUrl: './actividades.component.html',
  styleUrls: ['./actividades.component.css']
})
export class ActividadesComponent implements OnInit {
  
  actividades: any=[];
  actividad: any={};
  tituloModal:string = '';
  modalOptions: NgbModalOptions;
  urlActividadesBeneficiarios:string = '/actividadesBeneficiarios';
  agregarActividad:Boolean=false;
  
  constructor(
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
    this.listarActiviadades();
  }

  listarActiviadades(){
    this.actividades = [
      {idActividad: 1, tipo: 'BRIGADA', departamento:'ORURO', municipio:'CARACOLLO', lugar: 'COLISEO AA', desde:'21-06-2023', hasta: '22-06-2023', observacion:'Una observación', totalBeneficiarios:20, estadoActividad:'FINALIZADO'},
      {idActividad: 2, tipo: 'BRIGADA', departamento:'ORURO', municipio:'ORURO', lugar: 'PLAZA PRINCIPAL', desde:'01-08-2023', hasta: '02-08-2023', observacion:'', totalBeneficiarios:0, estadoActividad:'PENDIENTE'},
      {idActividad: 3, tipo: 'BRIGADA', departamento:'ORURO', municipio:'CARACOLLO', lugar: 'COLISEO AA', desde:'21-08-2023', hasta: '22-08-2023', observacion:'', totalBeneficiarios:55, estadoActividad:'PENDIENTE'},
      {idActividad: 4, tipo: 'FERIA', departamento:'ORURO', municipio:'MACHACAMARCA', lugar: 'COLEGIO AA', desde:'24-07-2023', hasta: '28-07-2023', observacion:'', totalBeneficiarios:32, estadoActividad:'EN PROCESO'}
    ];
  }

  close() {
    this.ngModal.dismissAll();
  }

  amActividad(modalActividad, item) {
    if(item==null){
      this.actividad = {};
      this.tituloModal= 'Agregar Actividad';
      this.agregarActividad = true;
    }else{
      this.actividad = item;
      this.tituloModal= 'Editar Actividad';
      this.agregarActividad = false;
    }
    this.ngModal.open(modalActividad, this.modalOptions);
  }

  getCargarReporte(mPdf, item) {
    this.ngModal.open(mPdf, this.modalOptions);
  }

  verActividad(mActividad, item) {
    this.ngModal.open(mActividad, this.modalOptions);
  }

}
