import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Actividad } from '../../../../entities/brigadas/actividades';
import { Departamento } from '../../../../entities/departamento';
import { Municipio } from '../../../../entities/municipio';
import { MunicipioService } from '../../services/municipio/municipio.service';
import { DepartamentoService } from '../../services/departamento/departamento.service';

@Component({
  selector: 'app-actividades',
  templateUrl: './actividades.component.html',
  styleUrls: ['./actividades.component.css']
})
export class ActividadesComponent implements OnInit {
  
  actividades: Actividad[];
  actividad: Actividad;
  tituloModal:string = '';
  modalOptions: NgbModalOptions;
  urlActividadesBeneficiarios:string = '/actividadesBeneficiarios';
  agregarActividad:Boolean=false;
  meses:any=[{mes:'ENERO'}, {mes:'FEBRERO'}, {mes:'MARZO'}, {mes:'ABRIL'}, {mes:'MAYO'}, {mes:'JUNIO'},
              {mes:'JULIO'},{mes:'AGOSTO'},{mes:'SEPTIEMBRE'},{mes:'OCTUBRE'},{mes:'NOVIEMBRE'},{mes:'DICIEMBRE'}];
  departamentos:Departamento[];
  municipios:Municipio[];
  tipos:any=[{tipo:'BRIGADA'}, {tipo:'FERIA'}];  

  constructor(
    private ngModal: NgbModal,
    private municipiosServices:MunicipioService,
    private departamentoServices: DepartamentoService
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
      {idActividad: 1, tipo: 'BRIGADA', mes:'AGOSTO', gestion:2023, municipio:1, lugar: 'COLISEO AA', desde:'21-06-2023', hasta: '22-06-2023', observacion:'Una observación', totalBeneficiarios:20, estadoActividad:'FINALIZADO'},
      {idActividad: 2, tipo: 'BRIGADA', mes:'AGOSTO', gestion:2023, municipio:1, lugar: 'PLAZA PRINCIPAL', desde:'01-08-2023', hasta: '02-08-2023', observacion:'', totalBeneficiarios:0, estadoActividad:'PENDIENTE'},
      {idActividad: 3, tipo: 'BRIGADA', mes:'AGOSTO', gestion:2023, municipio:2, lugar: 'COLISEO AA', desde:'21-08-2023', hasta: '22-08-2023', observacion:'', totalBeneficiarios:55, estadoActividad:'PENDIENTE'},
      {idActividad: 4, tipo: 'FERIA', mes:'AGOSTO', gestion:2023, municipio:3, lugar: 'COLEGIO AA', desde:'24-07-2023', hasta: '28-07-2023', observacion:'', totalBeneficiarios:32, estadoActividad:'PENDIENTE'}
    ];
  }

  getAllDepartamento(){
    this.departamentoServices.getAllDepartamentosActivos().subscribe((response) => {
      this.departamentos = response;
      this.getAllMunicipios(1);
    });
  }

  getAllMunicipios(id:number){
    this.municipiosServices.getMunicipioXDepartamento(id).subscribe((response) => {
      this.municipios = response;
    });
  }

  close() {
    this.ngModal.dismissAll();
  }

  amActividad(modalActividad, item) {
    this.getAllDepartamento();
    if(item==null || item==undefined){
      this.actividad = new Actividad();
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
