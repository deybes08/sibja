import { Component, OnInit } from '@angular/core';
import { NuevasInscritas } from '../../../../entities/Parametros/NuevasInscritas';
import { DepartamentoService } from '../../services/departamento/departamento.service';
import { Departamento } from '../../../../entities/departamento';
import { MunicipioService } from '../../services/municipio/municipio.service';
import { Municipio } from '../../../../entities/municipio';
import { default as Swal, default as swal } from 'sweetalert2';
import { NuevasHabilitadasSubsidioNacionalService } from './nuevas-habilitadas-subsidio-nacional.service';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';

@Component({
  selector: 'app-nuevas-habilitadas-subsidio-nacional',
  templateUrl: './nuevas-habilitadas-subsidio-nacional.component.html',
  styleUrls: ['./nuevas-habilitadas-subsidio-nacional.component.css'],
  styles: [`nz-select {
    width: 100%;
  }`]
})
export class NuevasHabilitadasSubsidioNacionalComponent implements OnInit {

  tituloPanel: string = 'REPORTE DE NUEVAS HABILITADAS A NIVEL NACIONAL - DEPARTAMENTO - MUNICIPIO';
  estadoCombo: boolean = false;
  cargandoReporte: boolean = false;
  reporteUrl: string;
  nombreReporte: string = 'nuevasInscritasNacional';

  nuevaInscrita: NuevasInscritas = new NuevasInscritas();
  departamentos: Departamento[];
  municipios: Municipio[];
  fechaHasta: Date = new Date();

  constructor(
    private departamentoService: DepartamentoService,
    private municipioService: MunicipioService,
    private nuevasNacionalService: NuevasHabilitadasSubsidioNacionalService
  ) { }

  ngOnInit() {
    this.getAllDepartamentos();
  }

  getAllDepartamentos() {
    this.departamentoService.getAllDepartamentosActivosReporte()
    .subscribe((response) => {
      this.departamentos = response;
    });
  }

  getMunicipiosByDepartamento() {
    this.municipioService
      .getAllMunicipiosByDepatamento(this.nuevaInscrita.idDepartamento)
      .subscribe((response) => {
        this.municipios = response;
        this.validarCombo();
      });
  }

  validarCombo(){
    if(this.nuevaInscrita.idDepartamento==0){
      this.estadoCombo = true;
    } else {
      this.estadoCombo = false;
    }
    this.nuevaInscrita.idMunicipio=0;
  }

  getCargarReporte(tipo){

    if(this.nuevaInscrita.fechaInicio === undefined || this.nuevaInscrita.fechaFin === undefined) {
      Swal.fire('Alerta!', 'Debe seleccionar la fecha inicial y la fecha final', 'warning');
    } else if(this.nuevaInscrita.idDepartamento == undefined) {
      Swal.fire('Alerta!', 'Debe seleccionar una opción en la lista desplegable de departamento', 'warning');
    } else {
      this.nuevaInscrita.tipo = tipo;
      this.cargandoReporte = true;
      
      if(this.nuevaInscrita.tipo === 'pdf'){
        this.deletehijo();
      } else {
        this.getReporteNuevasInscritasNacional();
      }
    }
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }

    this.getReporteNuevasInscritasNacional();
  }

  getReporteNuevasInscritasNacional() {   
    this.nuevasNacionalService.postReporteNuevasInscritasNacionalPdf(this.nuevaInscrita).pipe(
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
