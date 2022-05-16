import { Component, OnInit } from '@angular/core';
//import { FilepersonalService } from '../filepersonal/filepersonal.service';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { tap } from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Administrativo } from '../../../entities/Administrativo';
import { Empleado } from '../../../entities/empleado';
import { FilePersonal } from '../../../entities/filepersonal';
import { Medico } from '../../../entities/Medico';
import { EmpleadoService } from '../empleado/empleado.service';

@Component({
  selector: 'app-filepersonal',
  templateUrl: './filepersonal.component.html',
  styleUrls:['../../../components/paginador/paginador.component.css']
})
export class FilepersonalComponent implements OnInit {
  empleados: Empleado[];
  empleado: Empleado;
  filesPersonales: FilePersonal[];
  filesPersonal: FilePersonal;
  administrativos: Administrativo[];
  administrativo: Administrativo;
  medicos: Medico[];
  medico: Medico;

  tipoPersonal: string;
  total: number;
  tituloPanel: string = "ARCHIVOS PERSONALES";
  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;
  titulo: string; 
  modalOptions: NgbModalOptions;

  progreso: number = 0;
  b: any;
  ruta: any;
  rutaMemorandum: any;
  rutaTitulo: any;
  rutaCurso: any;
  rutaCas: any;
  rutaDocumento: any;

  generos: Object[];
  extension: Object[];

   /*******Para paginador*******/
   itemsPage:number;
   currenPage:number;
   totalElements:number;
   totalPages:number;
   pagina:number=0;  
 
   buscar:string;
   estado:string;
   pageSize:number;
   /****************************/

  constructor(
    private empleadoService: EmpleadoService, 
    private ngModal: NgbModal, 
    private activateRoute: ActivatedRoute, 
    private paginadorService: PaginadorService) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.buscar = '';
    this.tipoPersonal = 'ADMINISTRATIVO';
    this.ruta = '/condicionlaboral';
    this.rutaMemorandum = '/memorandum';
    this.rutaTitulo = '/titulo';
    this.rutaCurso = '/curso';
    this.rutaCas = '/cas';
    this.rutaDocumento = '/documento';

    this.rutaImagen = `${environment.host}/api/uploads/img/`;

    this.getEmpleados('ADMINISTRATIVO');
  }

  getAllEmpleados() {
    this.empleadoService.getAllEmpleados()
    .subscribe((response) => {
      this.empleados = response;
      this.total = this.empleados.length;
    });
  }

  amOpciones(am, empleado) {
    this.ngModal.open(am, this.modalOptions);
    this.titulo = 'OPCIONES';
    this.empleado = empleado;
  }

  getEmpleados(tipo){

    if(tipo == 'ADMINISTRATIVO') {
      this.getEmpleadoAdminstrativoByDescripcion();
    } else {
      this.getEmpleadoMedicoByDescripcion();
    }
  }

  getEmpleadoAdminstrativoByDescripcion() {

    this.administrativos = [];

    this.empleadoService.getEmpleadoAdministrativoByDescripcion(this.buscar == '' ? '*' : this.buscar, this.pagina)
    .subscribe((response) => {

      this.administrativos = response.content;

      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  getEmpleadoMedicoByDescripcion() {

    this.medicos = [];

    this.empleadoService.getEmpleadoMedicoByDescripcion(this.buscar == '' ? '*' : this.buscar, this.pagina)
    .subscribe((response) => {

      this.medicos = response.content;

      this.total = response.totalElements;

      this.itemsPage = response.pageable.pageSize;
      this.currenPage = response.pageable.pageNumber+1;
      this.totalElements = response.totalElements;
      this.totalPages = response.totalPages;
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }

  cambioPagina(event) {
    this.pagina = event-1; 

    if( this.tipoPersonal === 'ADMINISTRATIVO') {
      this.getEmpleadoAdminstrativoByDescripcion();
    } else {
      this.getEmpleadoMedicoByDescripcion();
    }
  };
}