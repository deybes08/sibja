import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Actividad } from '../../../../entities/brigadas/actividad';
import { Departamento } from '../../../../entities/departamento';
import { Municipio } from '../../../../entities/municipio';
import { MunicipioService } from '../../services/municipio/municipio.service';
import { DepartamentoService } from '../../services/departamento/departamento.service';
import { ActividadDTO } from '../../../../entities/brigadas/actividadDTO';
import { ActividadService } from './actividad.service';
import swal from "sweetalert2";
import { tap } from 'rxjs/operators';

@Component({
  selector: 'app-actividades',
  templateUrl: './actividades.component.html'
})
export class ActividadesComponent implements OnInit {
  
  actividades: Actividad[];
  actividad: Actividad;
  tituloModal:string = '';
  modalOptions: NgbModalOptions;
  modalOptionsPDF: NgbModalOptions;
  modalOptionsMd: NgbModalOptions;
  urlActividadesBeneficiarios:string = '/actividadesBeneficiarios';
  agregarActividad:Boolean=false;
  meses:any=[{mes:'ENERO'}, {mes:'FEBRERO'}, {mes:'MARZO'}, {mes:'ABRIL'}, {mes:'MAYO'}, {mes:'JUNIO'},
              {mes:'JULIO'},{mes:'AGOSTO'},{mes:'SEPTIEMBRE'},{mes:'OCTUBRE'},{mes:'NOVIEMBRE'},{mes:'DICIEMBRE'}];
  departamentos:Departamento[];
  departamento:Departamento;
  municipios:Municipio[];
  tipos:any=[{tipo:'BRIGADA'}, {tipo:'FERIA'}];  
 
  /*******Para paginador*******/
  itemsPage:number;
  currenPage:number;
  totalElements:number;
  totalPages:number;
  pagina:number=0;

  buscarMes:string='*';
  buscarDepartamento:string='*';
  buscarGestion:number=2023;
  estado:string;
  pageSize:number;
  total: number = 0;
  /*****************************/

  constructor(
    private ngModal: NgbModal,
    private municipiosServices:MunicipioService,
    private departamentoServices: DepartamentoService,
    private actividadService: ActividadService
  ) {
    this.modalOptionsPDF = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,      
      size: "xl",
    };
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
    this.listarActividades();
    this.getAllDepartamento();
  }

  listarActividades(){

    this.actividadService.getAllActividad(this.pagina,this.buscarMes == '' ? '*' : this.buscarMes, this.buscarDepartamento == '' ? '*' : this.buscarDepartamento, this.buscarGestion)
      .pipe(
        tap(response => {
          (response.content as Actividad[]).forEach(actividad => {});
        })
      ).subscribe(response => {
        this.actividades = response.content as Actividad[];
        this.total = response.totalElements;

        this.itemsPage = response.pageable.pageSize;
        this.currenPage = response.pageable.pageNumber+1;
        this.totalElements = response.totalElements;
        this.totalPages = response.totalPages;
     
      });
  }

  cambioPagina(event) {
    this.pagina = event-1;
    this.listarActividades();
  }

  getAllDepartamento(){
    this.departamentoServices.getAllDepartamentosActivos().subscribe((response) => {
      this.departamentos = response;
    });
  }

  getAllMunicipios(id:number){
    this.municipiosServices.getMunicipioXDepartamento(id).subscribe((response) => {
      this.municipios = response;
    });
  }

  compararDepartamento(o1: Departamento, o2: Departamento): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idDepartamento === o2.idDepartamento;
  }

  compararMunicipio(o1: Municipio, o2: Municipio): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idMunicipio === o2.idMunicipio;
  }

  close() {
    this.ngModal.dismissAll();
  }

  amActividad(modalActividad, item) {    
    if(item==null || item==undefined){
      this.actividad = new Actividad();
      this.tituloModal= 'Agregar Actividad';
      this.agregarActividad = true;
    }else{
      this.actividad = item;
      this.departamento = this.actividad.municipio.provincia.departamento;
      this.getAllMunicipios(this.actividad.municipio.provincia.departamento.idDepartamento);
      this.tituloModal= 'Editar Actividad';
      this.agregarActividad = false;
    }
    this.ngModal.open(modalActividad, this.modalOptions);
  }

  registrar(){
    console.log(this.actividad);
    this.actividadService.createActividad(this.actividad).subscribe((response) => {
      this.ngModal.dismissAll();
      this.listarActividades();
      swal.fire(
        "Nuevo Registro",
        `<b>${response.tipo} </b> : ${response.mensaje}`,
        "success"
      );
    });
  }

  bajaActividad(modalBajaActividad, item){
    this.ngModal.open(modalBajaActividad, this.modalOptionsMd);
  }

  getCargarReporte(mPdf, item) {
    this.ngModal.open(mPdf, this.modalOptionsPDF);
  }

  verActividad(mActividad, item) {
    this.ngModal.open(mActividad, this.modalOptions);
  }

}
