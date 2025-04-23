import { Component, OnInit } from '@angular/core';
import { IclockTransaction } from '../../../entitiesSecondary/IclockTransaction';
import { AsistenciaDto } from '../../../entities/Dto/AsistenciaDto';
import { MarcadosSpService } from './marcados-sp.service';

import swal from "sweetalert2";
import { SumatoriaDto } from '../../../entities/Dto/SumatoriaDto';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { ReportesService } from '../reportes/reportes.service';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';

@Component({
  selector: 'app-marcados-sp',
  templateUrl: './marcados-sp.component.html',
  styleUrls: ['./marcados-sp.component.css']
})
export class MarcadosSpComponent implements OnInit {

  total: number;
  tituloPanel: string = "MARCADOS";
  cargando:boolean;
  reporteUrl:string;

  empCode: string;
  fechaInicio: string;
  fechaFin: string;
  loading: boolean = false;

  marcados: IclockTransaction[];
  asistencias: AsistenciaDto[];
  sumatoria: SumatoriaDto;

  modalOptionsPDF: NgbModalOptions;

  constructor(
      private marcadosSpService: MarcadosSpService,
      private ngModal: NgbModal,
      private reporteService: ReportesService
    ) { 
      this.modalOptionsPDF = {
        backdrop: "static",
        backdropClass: "customBackdrop",
        keyboard: false,
        size: "xl",
      };
    }

  ngOnInit() {
    this.sumatoria = new SumatoriaDto();
    this.sumatoria.atraso = "00:00";
    this.sumatoria.jornada = "00:00";
  }

  getAllMarcadosProcesadosByPersona() {
    this.asistencias = null;
    this.sumatoria.atraso = "00:00";
    this.sumatoria.jornada = "00:00";
    this.loading = true;
    this.marcadosSpService.getAllMarcadosProcesadosByPersona(this.fechaInicio, this.fechaFin, this.empCode)
    .subscribe((response) => {
      this.asistencias = response;
      this.total = this.asistencias.length;
      this.loading = false;
      this.getSumatoria();
    });
  }

  sincronizarDatos() {
    this.loading = true;
    this.marcadosSpService.getSincronizarDatos()
    .subscribe((response) => {
      swal.fire(
        "Sincronización!",
        `${response.mensaje}`,
        "success"
      );
      this.loading = false;
    });
  }

  getSumatoria() {
    this.marcadosSpService.getSumatoriaMarcaldoSP(this.fechaInicio, this.fechaFin, this.empCode)
    .subscribe((response) => {
      this.sumatoria = response;
    });
  }

  getCargarReporte(fPdf){
      this.cargando = true;
      this.ngModal.open(fPdf, this.modalOptionsPDF);
      this.deletehijo();
    }
  
    deletehijo() {
      const removetag = document.getElementById('pdfvizualizador');
      while (removetag.firstChild) {
        removetag.removeChild(removetag.firstChild);
      }
  
      this.getReporte();
    }
  
    getReporte() { 
      this.reporteService.getReporteAsistenciaSP(this.empCode, this.fechaInicio, this.fechaFin).pipe(
        catchError(e => {
          swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
          this.cargando = false;
          return throwError(e);
        })
      ).subscribe(data => {
        const file = new Blob([data], {type: 'application/pdf'});
        this.reporteUrl = window.URL.createObjectURL(file);
        this.cargando = false;
        this.visualizarReporte();
      });    
    }
  
    visualizarReporte() {
  
      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizador').appendChild(reporte);
    }
  
    close() {
      this.ngModal.dismissAll();
    }
}
