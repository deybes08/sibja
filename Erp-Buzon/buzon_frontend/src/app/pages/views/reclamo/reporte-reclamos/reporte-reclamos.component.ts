import {Component, OnInit} from '@angular/core';
import {NgbDateStruct} from '@ng-bootstrap/ng-bootstrap';
import {danio, ddia, dfechafin, dfechainicio, dmes, formatdatepicker} from '../../../../config/constantes';
import {ParametrosReporte} from '../../../../parametros/ParametrosReporte';
import {LoginService} from '../../login/login.service';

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

  constructor(
    private loginService: LoginService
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
    this.nombreReporte = 'Reporte de reclamos registrados';
    this.reporteUrl = '';
  }

  getCargarReporte(tipo: string) {
    this.parametrosReporte.tipo = tipo;
    this.parametrosReporte.usuario = this.loginService.usuario.usuario;
    this.cargando = true;
    if (tipo === 'pdf') {
      this.deletehijo();
    }
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteReclamos();
  }

  getReporteReclamos() {
    this.cargando = false;
    this.visualizarReporte();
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
