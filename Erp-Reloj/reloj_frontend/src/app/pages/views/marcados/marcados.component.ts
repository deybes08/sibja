import { Component, OnInit } from '@angular/core';
import { AsistenciaDto } from '../../../entities/Dto/AsistenciaDto';
import { IclockTransaction } from '../../../entitiesSecondary/IclockTransaction';
import { MarcadosService } from './marcados.service';
import { SumatoriaDto } from '../../../entities/Dto/SumatoriaDto';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { ReportesService } from '../reportes/reportes.service';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';
import swal from "sweetalert2";

@Component({
  selector: 'app-marcados',
  templateUrl: './marcados.component.html',
  styleUrls:['../../../components/paginador/paginador.component.css']
})
export class MarcadosComponent implements OnInit {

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
    private marcadosService: MarcadosService,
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

  getAllMarcadosByPersona() {
    this.asistencias = null;
    this.sumatoria.atraso = "00:00";
    this.sumatoria.jornada = "00:00";
    this.loading = true;
    this.marcadosService.getAllMarcadosByPersona(this.empCode, this.fechaInicio, this.fechaFin)
    .subscribe((response) => {
      this.marcados = response;
      this.total = this.marcados.length;
      this.loading = false;
      this.getSumatoria();
    });
  }

  getAllMarcadosProcesadosByPersona() {
    this.asistencias = null;
    this.sumatoria.atraso = "00:00";
    this.sumatoria.jornada = "00:00";
    this.loading = true;
    this.marcadosService.getAllMarcadosProcesadosByPersona(this.fechaInicio, this.fechaFin, this.empCode)
    .subscribe((response) => {
      this.asistencias = response;
      this.total = this.asistencias.length;
      this.loading = false;
      this.getSumatoria();
    });
  }

  vaciarCampos() {
    this.empCode = '';
    this.fechaInicio = null;
    this.fechaFin = null;
  }

  getSumatoria() {
    this.marcadosService.getSumatoriaMarcaldoNLP(this.fechaInicio, this.fechaFin, this.empCode)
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
        this.reporteService.getReporteAsistenciaNacional(this.empCode, this.fechaInicio, this.fechaFin).pipe(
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
