import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import {catchError, tap} from 'rxjs/operators';
import { environment } from '../../../../environments/environment';
import { PaginadorService } from '../../../components/paginador/paginador.service';
import { Administrativo } from '../../../entities/Administrativo';
import { Empleado } from '../../../entities/empleado';
import { FilePersonal } from '../../../entities/filepersonal';
import { Medico } from '../../../entities/Medico';
import { EmpleadoService } from '../empleado/empleado.service';
import {ParametrosReporteFilePersonal} from '../../../parametros/ParametrosReporteFilePersonal';
import {LoginService} from '../login/login.service';
import {FilePersonalService} from './file-personal.service';
import swal from 'sweetalert2';
import {throwError} from 'rxjs';
import { ReportePersonalService } from '../reportes-personal/reporte-personal.service';

@Component({
  selector: 'app-filepersonal',
  templateUrl: './filepersonal.component.html',
  styleUrls: ['file-personal.component.css']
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
  tituloPanel: string = "FILE PERSONAL";
  rutaImagen: string;
  rutaImagenDefault: string = `${environment.host}/image/user.png`;
  titulo: string;
  modalOptions: NgbModalOptions;

  progreso: number = 0;
  b: any;
  ruta: any;
  rutaMemorandum: any;
  rutaMemorandumOtros: any;
  rutaTitulo: any;
  rutaCurso: any;
  rutaCas: any;
  rutaDocumento: any;

  generos: Object[];
  extension: Object[];
  cargandoReporte: boolean;
  parametrosReporteFile: ParametrosReporteFilePersonal;
  reporteUrl: string;
  tipo: string;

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

  rutaExperienciaLaboral: any;
  unidades: any;
  iduo: number;

  constructor(
    private empleadoService: EmpleadoService,
    private ngModal: NgbModal,
    private loginService: LoginService,
    private filePersonalService: FilePersonalService,
    private reporteServicePersonal: ReportePersonalService
  ) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg'
    };
  }

  ngOnInit() {
    this.iduo = 0;
    this.recuperaTipoPersonal();
    this.recuperarvalorBusqueda();
    this.ruta = '/condicionlaboral';
    this.rutaMemorandum = '/memorandum';
    this.rutaMemorandumOtros = '/memorandumotros';
    this.rutaTitulo = '/titulo';
    this.rutaCurso = '/curso';
    this.rutaCas = '/cas';
    this.rutaDocumento = '/documento';
    this.rutaExperienciaLaboral = '/experiencialaboral';

    this.rutaImagen = `${environment.host}/api/uploads/img/`;

    this.getEmpleados(this.tipoPersonal);
    this.cargandoReporte = false;
    this.getUnidadesOrganizacionales();

  }

  recuperaTipoPersonal (){
    if(localStorage.getItem('tp')=='null' || localStorage.getItem('tp')==undefined){
      this.tipoPersonal= 'ADMINISTRATIVO';
      //this.tipo = 'administrativo';
    }else{
      this.tipoPersonal=localStorage.getItem('tp');
    }
  }

  recuperarvalorBusqueda(){
    if(localStorage.getItem('vb')=='null' || localStorage.getItem('vb')==undefined){
      this.buscar= '';
    }else{
      this.buscar=localStorage.getItem('vb');
    }
  }

  limpiarBusqueda(){
    this.buscar= '';
    localStorage.setItem('vb', '');
    this.getEmpleados(this.tipoPersonal);
  }

  agregarValorBusqueda(valor){
    localStorage.setItem('vb', valor);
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
    localStorage.setItem('tp', tipo);
    localStorage.setItem('vb', this.buscar);
    
    if(tipo == 'ADMINISTRATIVO') {
      this.tipo = 'administrativo';
      this.getEmpleadoAdminstrativoByDescripcion();
    } else {
      this.tipo = 'medico';
      this.getEmpleadoMedicoByDescripcion();
    }
  }

  getEmpleadoAdminstrativoByDescripcion() {

    this.administrativos = [];

    this.empleadoService.getEmpleadoAdministrativoInfraestructuraCondicion(this.buscar == '' ? '*' : this.buscar, this.pagina, this.iduo)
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
    this.empleadoService.getEmpleadoMedicoInfraestructuraCondicion(this.buscar == '' ? '*' : this.buscar, this.pagina, this.iduo)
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

  verFilePersonal(empleado: any, tipo: string) {
    this.parametrosReporteFile =  new ParametrosReporteFilePersonal(tipo, empleado.id_file_personal, this.loginService.usuario.usuario, empleado.foto);
    if (tipo === 'pdf') {
      this.deletehijo();
    } else {

      this.getCargarReporteFilePersonal();
    }

  }

  getCargarReporteFilePersonal() {
    this.cargandoReporte = true;
    this.filePersonalService.getReporteFilePersonal(this.parametrosReporteFile).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        return throwError(e);
      })
    ).subscribe(data => {
      this.cargandoReporte = false;
      const file = new Blob([data], {type: 'application/' + this.parametrosReporteFile.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.visualizarReporte();
    });
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getCargarReporteFilePersonal();
  }

  visualizarReporte() {
    if (this.parametrosReporteFile.tipo === 'pdf') {

      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizador').appendChild(reporte);
    }

    if (this.parametrosReporteFile.tipo === 'xlsx') {
      const reporte = document.createElement('a');
      reporte.setAttribute('style', 'display:none;');
      document.body.appendChild(reporte);
      reporte.href = this.reporteUrl;
      reporte.download = 'SolicitudPermisos.' + this.parametrosReporteFile.tipo;
      reporte.click();
    }

  }

  getUnidadesOrganizacionales () {
    if(this.tipoPersonal=='ADMINISTRATIVO'){
      this.reporteServicePersonal.getUnidadesOrganizacionalesCompleto().subscribe((data) => {
        this.unidades = data;  
      });
    }else{  
      this.reporteServicePersonal.getUnidadesOrganizacionales().subscribe((data) => {
        this.unidades = data;      
      });
    }
    
  }

}
