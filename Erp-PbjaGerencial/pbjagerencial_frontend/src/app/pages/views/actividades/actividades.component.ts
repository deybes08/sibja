import { Component, OnInit } from '@angular/core';
import { Departamento } from '../../../entities/departamento';
import { DepartamentoService } from '../services/departamento/departamento.service';
import { ParametroActividadDTO } from '../../../entities/dto/ParametroActividadDTO';
import { ActividadesService } from '../services/actividades/actividades.service';
import { CataActividad } from '../../../entities/CataActividad';
import { formatdatepicker } from '../../../config/constantes';
import { NgbDateStruct } from '@ng-bootstrap/ng-bootstrap';

import Swal from 'sweetalert2';

@Component({
  selector: 'app-actividades',
  templateUrl: './actividades.component.html',
  styleUrls: ['./actividades.component.css']
})
export class ActividadesComponent implements OnInit {

  tituloPanel: string = "Reporte de actividades";
  formatdatepicker = formatdatepicker;
  fechaInicio: NgbDateStruct;
  fechaFin: NgbDateStruct;

  ddepartamentos: Departamento[];
  parametro: ParametroActividadDTO = new ParametroActividadDTO();
  actividades: CataActividad[];
  carga: boolean = false;
  reporteURL: string;
  nombreReporte: string = 'ActividadesDepartamento';

  constructor(
    private departamentoService: DepartamentoService,
    private actividadService: ActividadesService
  ) { }

  ngOnInit() {
    this.getDepartamentos();
    this.getActividades();
  }

  getDepartamentos() { 
    this.departamentoService.getAllDepartamentos()
    .subscribe((response) => {
      this.ddepartamentos = response;
    });
  }

  getActividades() { 
    this.actividadService.getAllActividadesActivos()
    .subscribe((response) => {
      this.actividades = response;
    });
  }

  generarReporte(tipo:string) {
    if (this.parametro.idDepartamento == undefined){
      Swal.fire('Alerta!','Debe seleccionar el departamento','warning');
      return;
    }

    if (this.parametro.fechaInicio == null){
      Swal.fire('Alerta!','Debe ingresar la fecha Del:','warning');
      return;
    }

    if (this.parametro.fechaFin == null){
      Swal.fire('Alerta!','Debe ingresar la fecha Hasta','warning');
      return;
    }

    this.parametro.tipo = tipo;

    if(tipo === 'pdf'){
      this.deletehijo();
      this.getReportePdf();
    } else {
      this.getReportePdf();
    }
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getReportePdf(){
    this.carga = true;
    this.actividadService.getReporteActividades(this.parametro).subscribe( data=> {
      const file = new Blob([data], { type: 'application/' + this.parametro.tipo });
      this.reporteURL = window.URL.createObjectURL(file);
      this.carga = false;
      this.visualizarReporte();
    })
  }

  visualizarReporte(){
    if(this.parametro.tipo == 'pdf'){

      const reporte = document.createElement("embed");
      reporte.setAttribute("style", "display:block;");
      reporte.src = this.reporteURL;
      reporte.type = "application/pdf"
      reporte.width = "100%"
      reporte.height = "600px"
      document.getElementById("pdfvizualizador").appendChild(reporte);
    }

    if(this.parametro.tipo== 'xlsx'){
      const reporte = document.createElement("a");
      reporte.setAttribute("style", "display:none;");
      document.body.appendChild(reporte);
      reporte.href = this.reporteURL;
      reporte.download = this.nombreReporte+"."+this.parametro.tipo;
      reporte.click();
    }
  }
  
}
