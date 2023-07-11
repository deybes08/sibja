import { Component, OnInit } from '@angular/core';
import { NuevasInscritas } from '../../../../entities/Parametros/NuevasInscritas';
import { ReporteNacionalGraficoService } from './reporte-nacional-grafico.service';
import { default as Swal, default as swal } from 'sweetalert2';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';

@Component({
  selector: 'app-reporte-nacional-grafico',
  templateUrl: './reporte-nacional-grafico.component.html',
  styleUrls: ['./reporte-nacional-grafico.component.css']
})
export class ReporteNacionalGraficoComponent implements OnInit {

  nuevaInscrita: NuevasInscritas = new NuevasInscritas();

  tituloPanel: string = 'REPORTE DE NUEVAS HABILITADAS A NIVEL NACIONAL';
  fechaHasta: Date = new Date('Jul 12 2011');
  cargandoReporte: boolean = false;
  reporteUrl: string;
  nombreReporte: string = 'nuevasInscritasNacional';
  tituloReporte: string = this.tituloPanel;

  constructor(
    private reporteGraficoService: ReporteNacionalGraficoService
  ) { 
  }

  ngOnInit() {
  }

  getCargarReporte(tipo){

    if(this.nuevaInscrita.fechaInicio === undefined || this.nuevaInscrita.fechaFin === undefined) {
      Swal.fire('Alerta!', 'Debe seleccionar la fecha inicial y la fecha final', 'warning');
    } else {
      this.nuevaInscrita.tipo = tipo;
      this.cargandoReporte = true;
      
      if(this.nuevaInscrita.tipo === 'pdf'){
        this.deletehijo();
      } else {
        this.getReporteNuevasInscritasGrafico();
      }
    }
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }

    this.getReporteNuevasInscritasGrafico();
  }

  getReporteNuevasInscritasGrafico() {   
    this.reporteGraficoService.postReporteNuevasInscritasGraficoPdf(this.nuevaInscrita).pipe(
      catchError(e => {
        Swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargandoReporte = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/pdf'});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargandoReporte = false;
      this.visualizarReporte();
    });
  }

  getCargarReporteExcel(tipo){

    if(this.nuevaInscrita.fechaInicio === undefined || this.nuevaInscrita.fechaFin === undefined) {
      Swal.fire('Alerta!', 'Debe seleccionar la fecha inicial y la fecha final', 'warning');
    } else {
      this.nuevaInscrita.tipo = tipo;
      this.cargandoReporte = true;
      this.getReporteNuevasInscritasPlano();
    }
  }

  getReporteNuevasInscritasPlano() {   
    this.reporteGraficoService.postReporteNuevasInscritasGraficoExcelPlano(this.nuevaInscrita).pipe(
      catchError(e => {
        Swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargandoReporte = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/pdf'});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargandoReporte = false;
      this.visualizarReporte();
    });
  }

  visualizarReporte() {
    if(this.nuevaInscrita.tipo == 'pdf') {
      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizador').appendChild(reporte);
    }

    if(this.nuevaInscrita.tipo == 'xlsx') {
      const reporte = document.createElement("a");
      reporte.setAttribute("style", "display:none;");
      document.body.appendChild(reporte);
      reporte.href = this.reporteUrl;
      reporte.download = this.nombreReporte+"."+this.nuevaInscrita.tipo;
      reporte.click();
    } 
  }
}
