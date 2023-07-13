import { Component, OnInit } from "@angular/core";
import { throwError } from "rxjs";
import { catchError } from "rxjs/operators";
import { default as Swal } from 'sweetalert2';
import { NuevasInscritas } from "../../../../entities/Parametros/NuevasInscritas";
import { CentroSalud } from "../../../../entities/centroSalud";
import { Municipio } from "../../../../entities/municipio";
import { CentroSaludService } from "../../services/centro-salud/centro-salud.service";
import { MunicipioService } from "../../services/municipio/municipio.service";
import { NuevasInscritasSubsidioService } from "./nuevas-inscritas-subsidio.service";

@Component({
  selector: "app-nuesvas-inscritas-subsidio",
  templateUrl: "./nuesvas-inscritas-subsidio.component.html",
  styleUrls: ["./nuesvas-inscritas-subsidio.component.css"],
})
export class NuesvasInscritasSubsidioComponent implements OnInit {
  centrosSalud: CentroSalud[];
  centroSalud: CentroSalud;
  municipios: Municipio[];
  municipio: Municipio;
  nuevaInscrita: NuevasInscritas = new NuevasInscritas();

  tituloPanel: string = 'REPORTE DE NUEVAS HABILITACIONES AL SUBSIDIO';
  tituloReporte: string = 'Reporte de nuevas habilitaciones al SUPPV';
  cargandoReporte: boolean = false;
  estadoCombo: boolean = false;
  reporteUrl: string;
  nombreReporte: string = 'nuevasInscritas';
  fechaHasta: Date = new Date();

  constructor(
    private centroSaludService: CentroSaludService,
    private municipioService: MunicipioService,
    private nuevaInscritasService: NuevasInscritasSubsidioService
  ) {
  }

  ngOnInit() {
    this.getMunicipiosAsignados();
  }

  getMunicipiosAsignados() {
    this.municipioService.getAllMunicipiosAsignados().subscribe((response) => {
      this.municipios = response;
    });
  }

  getEstablecimientosSaludAsignados() {
    this.centroSaludService
      .getAllCentrosSaludByMedicoReporte(this.nuevaInscrita.idMunicipio)
      .subscribe((response) => {
        this.centrosSalud = response;
      });
  }

  validarCombo(){
    if(this.nuevaInscrita.idMunicipio==0){
      this.nuevaInscrita.idCentroSalud=0;
      this.estadoCombo = true;
    } else {
      this.estadoCombo = false;
    }
  }

  getCargarReporteNuevasInscritas(tipo) {
    this.nuevaInscrita.tipo = tipo;
    if(this.nuevaInscrita.fechaInicio === undefined || this.nuevaInscrita.fechaFin === undefined) {
      Swal.fire('Alerta!', 'Debe seleccionar la fecha inicio y la fecha fin', 'warning');
    } else if(this.nuevaInscrita.idMunicipio == undefined) {
      Swal.fire('Alerta!', 'Debe seleccionar una opción en la lista desplegable de municipio', 'warning');
    } else if(this.nuevaInscrita.idCentroSalud == undefined){
      Swal.fire('Alerta!', 'Debe seleccionar una opción en la lista desplegable del establecimiento de salud', 'warning');
    } else {
      this.cargandoReporte = true;
      if(this.nuevaInscrita.tipo === 'pdf'){
        this.deletehijo();
      } else {
        this.getReporteNuevasInscritas();
      }
    }
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteNuevasInscritas();
  }

  getReporteNuevasInscritas() {   
    this.nuevaInscritasService.postReporteNuevasInscritasPorMedicoPdf(this.nuevaInscrita).pipe(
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

    this.nuevaInscrita.tipo = tipo;
    if(this.nuevaInscrita.fechaInicio === undefined || this.nuevaInscrita.fechaFin === undefined) {
      Swal.fire('Alerta!', 'Debe seleccionar la fecha inicio y la fecha fin', 'warning');
    } else if(this.nuevaInscrita.idMunicipio == undefined) {
      Swal.fire('Alerta!', 'Debe seleccionar una opción en la lista desplegable de municipio', 'warning');
    } else if(this.nuevaInscrita.idCentroSalud == undefined){
      Swal.fire('Alerta!', 'Debe seleccionar una opción en la lista desplegable del establecimiento de salud', 'warning');
    } else {
      this.cargandoReporte = true;
      this.getReporteNuevasInscritasPlano();
    }
  }

  getReporteNuevasInscritasPlano() {   
    this.nuevaInscritasService.postReporteNuevasInscritasPorMedicoExcel(this.nuevaInscrita).pipe(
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
