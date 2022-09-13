import { Component, OnInit } from '@angular/core';
import {NgbDateStruct} from '@ng-bootstrap/ng-bootstrap';
import {danio, ddia, dfechafin, dfechainicio, dmes, formatdatepicker} from '../../../../config/constantes';
import {ParametrosReporte} from '../../../../parametros/ParametrosReporte';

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

  constructor() {
    this.fechainicio = { year: danio, month: 1, day: 1 };
    this.fechafin = { year: danio, month: dmes, day: ddia };
  }

  ngOnInit() {
    this.tituloPanel = 'Reporte de Reclamos';
    this.deshabilitar = false;
    this.cargando = true;
    this.parametrosReporte.fechaInicio = dfechainicio;
    this.parametrosReporte.fechaFin = dfechafin;
  }

  getCargarReporte (tipo: string) {
    return true;
  }

  getCargarReporteExcel (tipo: string) {
    return true;
  }
}
