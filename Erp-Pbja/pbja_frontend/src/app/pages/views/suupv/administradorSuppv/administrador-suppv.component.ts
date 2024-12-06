import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { ActivatedRoute } from "@angular/router";
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { SubsidioService } from '../../services/subsidio/subsidio.service';
import { ReporteBeneficiariaService } from '../reporte/reporte-beneficiaria.service';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';
import Swal from 'sweetalert2';
import { bloquearRetrocesoNavegador } from '../../../../config/constantes';
import { ReporteDetalleSubsidioService } from '../reporte/reporte-detalle-subsidio.service';

@Component({
  selector: 'app-administrador-suppv',
  templateUrl: './administrador-suppv.component.html',
  styleUrls: ['./administrador-suppv.component.css']
})
export class AdministradorSuppvComponent implements OnInit {

  tituloPanel: string = "Administrador SUPPV";
  urlNuevoRegistro: string = "/inscripcionEmbarazo";
  urlVerSubsidio: string = "/";
  urlDetalle: string='/detalleSubsidio'; 
  beneficiario: any;
  tituloModal:string='Datos Beneficiaria';
  modalOptions: NgbModalOptions;
  urlVolver: any='/beneficiario'; 
  subsidioActivo:boolean=false;
  idPersona:number=Number(this.route.snapshot.paramMap.get("idpersona"));
  idSubsidio:number;
  cargandoReporte:boolean=false;
  reporteUrl: string;
  modalOptionsPdf: NgbModalOptions;
  subsidios:any=[];
  tituloReporte: string = 'DATOS DE LA BENEFICIARIA';
  cargando:boolean=false;

  formManagement:string=this.route.snapshot.paramMap.get("formManagement");
  
  urlFormsManagementReturn: string='/gestionFormularioSubsidio';
  urlFormsManagementSubsidyDetail: string='/gestionFormularioSubsidio/detalleSubsidio'; 
  urlFormsManagementInscriptionPregnancy: string = "/gestionFormularioSubsidio/inscripcionEmbarazo";

  constructor(
    private ngModal: NgbModal,
    private route: ActivatedRoute,
    private beneficiarioService: BeneficiarioService,
    private subsidioService: SubsidioService,
    private reporteBeneficiaria: ReporteBeneficiariaService,
    private reporteDetalleSubsidioService: ReporteDetalleSubsidioService
  ) { 
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    };
    this.modalOptionsPdf = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: 'xl'
    };
  }

  ngOnInit() {
    bloquearRetrocesoNavegador();
    this.getBeneficiario();
    this.verificarSubsidioActivo();
    this.listarSubsidiosAsignados();
  }

  getBeneficiario() {
    this.beneficiarioService.getBeneficiarioId(this.idPersona).subscribe((response) => {
      this.beneficiario = response.beneficiario;  
      this.beneficiario.menorDeEdadMensaje = response.menorDeEdadMensaje;
      this.beneficiario.edadPersona = response.edadPersona;
    });
  }  

  verificarSubsidioActivo() {
    this.cargando=true;
    this.subsidioService.verificarSubsidio(this.idPersona).subscribe((response) => {
      if(response.length>0){
        this.subsidioActivo=true;
        this.idSubsidio = response[0].idSubsidio;
        this.cargando=false;
      }      
    });
  } 

  listarSubsidiosAsignados() {
    this.subsidioService.subsidiosAsignados(this.idPersona).subscribe((response) => {
      this.subsidios= response;
    });
  } 
  
  close() {
    this.ngModal.dismissAll();
  }

  getCargarReporte(mPdf) {
    this.ngModal.open(mPdf, this.modalOptionsPdf);
    this.cargandoReporte = true;
    this.deletehijo();
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteBeneficiaria();
  }

  getReporteBeneficiaria() {
    
    this.reporteBeneficiaria.getReporteBeneficiariaPdf(this.idPersona).pipe(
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

  getDetalleSubsidioReporte(detallePdf, idSubsidio) {
    this.ngModal.open(detallePdf, this.modalOptionsPdf);
    this.cargandoReporte = true;
    this.deletehijoDetalleSubsidio(idSubsidio);
  }

  deletehijoDetalleSubsidio(idPaqueteHabilitado) {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteDetalleSubsidio(idPaqueteHabilitado);
  }

  getReporteDetalleSubsidio(idSubsidio) {    
    this.tituloReporte = 'Reporte detalle subsidio';
    this.reporteDetalleSubsidioService.getReporteDetalleSubsidioPdf(idSubsidio).pipe(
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

}
