import {Component, OnInit} from '@angular/core';
import {NgbDateStruct} from '@ng-bootstrap/ng-bootstrap';
import {danio, ddia, dfechafin, dfechainicio, dmes, formatdatepicker} from '../../../../config/constantes';
import {ParametrosReporte} from '../../../../parametros/ParametrosReporte';
import {LoginService} from '../../login/login.service';
import {ReclamoService} from '../reclamo.service';
import {catchError} from 'rxjs/operators';
import swal from 'sweetalert2';
import {throwError} from 'rxjs';
import {UsuarioService} from '../../usuario/usuario.service';

@Component({
  selector: 'app-reporte-reclamos',
  templateUrl: './reporte-reclamos.component.html',
  styleUrls: []
})
export class ReporteReclamosComponent implements OnInit {

  tituloPanel: string;
  fechainicio: NgbDateStruct;
  fechafin: NgbDateStruct;
  deshabilitar: boolean;
  cargando: boolean;
  formatdatepicker = formatdatepicker;
  parametrosReporte: ParametrosReporte = new ParametrosReporte();
  nombreReporte: string;
  reporteUrl: string;
  dptosUsuario: any;

  constructor(
    private loginService: LoginService,
    private reclamoService: ReclamoService,
    private usuarioService: UsuarioService
  ) {
    this.fechainicio = {year: danio, month: 1, day: 1};
    this.fechafin = {year: danio, month: dmes, day: ddia};
  }

  ngOnInit() {
    this.tituloPanel = 'Reporte de Reclamos';
    this.deshabilitar = false;
    this.cargando = false;
    this.parametrosReporte.fechaInicio = dfechainicio;
    this.parametrosReporte.fechaFin = dfechafin;
    this.parametrosReporte.departamento = 1;
    this.nombreReporte = 'Reporte de reclamos registrados';
    this.reporteUrl = '';
    this.getAllDepartamentosUsuario();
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
    }
    this.getReporteReclamos();
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteReclamos();
  }

  getReporteReclamos() {
    this.reclamoService.getReporteReclamoBancaria(this.parametrosReporte).pipe(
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

  getCargarReporteExcel(tipo: string) {
    this.cargando = false;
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
