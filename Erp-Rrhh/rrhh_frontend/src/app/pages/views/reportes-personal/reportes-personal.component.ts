import {Component, OnInit} from '@angular/core';
import {NgbDateStruct} from '@ng-bootstrap/ng-bootstrap';
import {LoginService} from '../login/login.service';
import {ReportePersonalService} from './reporte-personal.service';
import {catchError} from 'rxjs/operators';
import swal from 'sweetalert2';
import {throwError} from 'rxjs';
import {UsuarioService} from '../usuario/usuario.service';
import {ParametrosReporte} from '../../../parametros/ParametrosReporte';

@Component({
  selector: 'app-reportes-personal',
  templateUrl: './reportes-personal.component.html'
})
export class ReportesPersonalComponent implements OnInit {

  tituloPanel: string;
  fechainicio: NgbDateStruct;
  fechafin: NgbDateStruct;
  deshabilitar: boolean;
  cargando: boolean;
  parametrosReporte: ParametrosReporte =  new ParametrosReporte();
  nombreReporte: string;
  reporteUrl: string;
  dptosUsuario: any;

  constructor(
    private loginService: LoginService,
    private reporteService: ReportePersonalService,
    private usuarioService: UsuarioService
  ) {
    
  }

  ngOnInit() {
    this.tituloPanel = 'Reporte del Personal';
    this.deshabilitar = false;
    this.cargando = false;
    this.parametrosReporte.departamento = 0;
    this.parametrosReporte.provincia = 0;
    this.parametrosReporte.municipio = 0;
    this.nombreReporte = 'Reporte por Centros de Salud';
    this.reporteUrl = '';
    this.getAllDepartamentosUsuario();
    this.parametrosReporte.condicionLaboral= 'TODOS';

  }

  getAllDepartamentosUsuario () {
    const { idusuario } = this.loginService.usuario;
    this.usuarioService.getAllDepartamentosUsuario(idusuario).subscribe((data) => {
      this.dptosUsuario = data.departamentos;
    });
  }

  getCargarReporte(tipo: string) {
    this.parametrosReporte.tipo = tipo;
    this.parametrosReporte.usuario = this.loginService.usuario.usuario;
    this.cargando = true;
    if (tipo === 'pdf') {
      this.deletehijo();
    } else {

      this.getReportePersonal();
    }
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReportePersonal();
  }

  getReportePersonal() {   
    this.reporteService.getReportePersonal(this.parametrosReporte).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporte();
    });
   
  }

  // reporte excel crudo
  getCargarReporteExcel(tipo: string) {
    this.cargando = true;
    this.parametrosReporte.tipo = tipo;

    this.reporteService.getReporteePersonalExcel(this.parametrosReporte).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporte();
    });
    
  }

  visualizarReporte() {
    if (this.parametrosReporte.tipo === 'pdf') {

      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizador').appendChild(reporte);
    }

    if (this.parametrosReporte.tipo === 'xlsx') {
      const reporte = document.createElement('a');
      reporte.setAttribute('style', 'display:none;');
      document.body.appendChild(reporte);
      reporte.href = this.reporteUrl;
      reporte.download = this.nombreReporte + '.' + this.parametrosReporte.tipo;
      reporte.click();
    }

  }

}
