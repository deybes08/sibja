import { Component, OnInit } from '@angular/core';
import { ReporteAvanceConsultorService } from './reporte-avance-consultor.service';
import { ParametrosReporte } from '../../../entities/parametrosReporte';

@Component({
  selector: 'app-reporte-avance-consultor',
  templateUrl: './reporte-avance-consultor.component.html',
  styleUrls: ['./reporte-avance-consultor.component.css']
})
export class ReporteAvanceConsultorComponent implements OnInit {

  tituloPanel: string = 'Reporte avances';
  carga: boolean = false;
  reporteURL: string;
  dparametrosReporte: ParametrosReporte = new ParametrosReporte();

  constructor(private reporteAvanceConsultorService: ReporteAvanceConsultorService) { }

  ngOnInit() {
  }

  getCargarReporte(){
    this.carga = true;
    this.deletehijo();
    
    this.getReporteGrafico();
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getReporteGrafico(){
    this.reporteAvanceConsultorService.getRegistroPaqueteGrafico().subscribe( data => {
      const file = new Blob([data], { type: 'application/pdf' });
      this.reporteURL = window.URL.createObjectURL(file);
      this.carga = false;
      this.visualizarReporte();
    })
  }

  visualizarReporte(){
      const reporte = document.createElement("embed");
      reporte.setAttribute("style", "display:block;");
      reporte.src = this.reporteURL;
      reporte.type = "application/pdf"
      reporte.width = "100%"
      reporte.height = "600px"
      document.getElementById("pdfvizualizador").appendChild(reporte);
  }

}
