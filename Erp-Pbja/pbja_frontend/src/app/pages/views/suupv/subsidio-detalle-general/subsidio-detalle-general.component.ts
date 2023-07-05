import { Component, OnInit } from '@angular/core';
import { CentroSalud } from '../../../../entities/centroSalud';
import { Municipio } from '../../../../entities/municipio';
import { NuevasInscritas } from '../../../../entities/Parametros/NuevasInscritas';
import { CentroSaludService } from '../../services/centro-salud/centro-salud.service';
import { MunicipioService } from '../../services/municipio/municipio.service';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { default as Swal, default as swal } from 'sweetalert2';
import { SubsidioDetalleGeneralService } from './subsidio-detalle-general.service';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';

@Component({
  selector: 'app-subsidio-detalle-general',
  templateUrl: './subsidio-detalle-general.component.html',
  styleUrls: ['./subsidio-detalle-general.component.css']
})
export class SubsidioDetalleGeneralComponent implements OnInit {

  centrosSalud: CentroSalud[];
  centroSalud: CentroSalud;
  municipios: Municipio[];
  municipio: Municipio;
  nuevaInscrita: NuevasInscritas = new NuevasInscritas();

  tituloPanel: string = 'REPORTE DE NUEVAS INSCRITAS AL SUBSIDIO';
  tituloReporte: string = 'Reporte detallado de habilitación al SUPPV';
  cargandoReporte: boolean = false;
  estadoCombo: boolean = false;
  reporteUrl: string;

  modalOptionsPdf: NgbModalOptions;

  constructor(
    private centroSaludService: CentroSaludService,
    private municipioService: MunicipioService,
    private ngModal: NgbModal,
    private subsidioService: SubsidioDetalleGeneralService
  ) {
    this.modalOptionsPdf = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: 'xl'
    };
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

  getCargarReporteSubsidioMedico(detalleSubsidioPdf) {
    if(this.nuevaInscrita.fechaInicio === undefined || this.nuevaInscrita.fechaFin === undefined) {
      Swal.fire('Alerta!', 'Debe seleccionar la fecha inicio y la fecha fin', 'warning');
    } else if(this.nuevaInscrita.idMunicipio == undefined) {
      Swal.fire('Alerta!', 'Debe seleccionar una opción en la lista desplegable de municipio', 'warning');
    } else if(this.nuevaInscrita.idCentroSalud == undefined){
      Swal.fire('Alerta!', 'Debe seleccionar una opción en la lista desplegable del establecimiento de salud', 'warning');
    } else {
      this.ngModal.open(detalleSubsidioPdf, this.modalOptionsPdf);
      this.cargandoReporte = true;
      this.deletehijo();
    }
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteSubsidioMedico();
  }

  getReporteSubsidioMedico() {   
    this.subsidioService.postReporteSubsidioMedicoPdf(this.nuevaInscrita).pipe(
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
