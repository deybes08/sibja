import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';
import Swal from 'sweetalert2';
import { BeneficiarioService } from '../../beneficiario/beneficiario.service';
import { ReporteBeneficiariaService } from '../../reporte/reporte-beneficiaria.service';
import { SubsidioService } from '../../../services/subsidio/subsidio.service';
import { Subsidio } from '../../../../../entities/suppv/subsidio';
import { EmbarazoService } from '../../../services/embarazo/embarazo.service';
import { bloquearRetrocesoNavegador } from '../../../../../config/constantes';
import { ReporteResumenSubsidioService } from '../../reporte/reporte-resumen-subsidio.service';

@Component({
  selector: 'app-completed',
  templateUrl: './completed.component.html',
  styleUrls: ['./completed.component.css']
})
export class CompletedComponent implements OnInit {

  tituloPanel: string = "Finalizado";
  urlNuevoRegistro: string = "/gestionFormularioSubsidio/inscripcionEmbarazo";
  urlVolver: string='/gestionFormularioSubsidio/personaAutorizada'; 
  urlDetalle: string='/gestionFormularioSubsidio/detalleSubsidio'; 
  beneficiario:any;
  modalOptions: NgbModalOptions;
  modalOptionsMd: NgbModalOptions;
  tituloModal:string;
  tituloReporte: string = 'DATOS DE LA BENEFICIARIA';;
  idpersona:number=Number(this.route.snapshot.paramMap.get("idpersona"));
  idSubsidio:number=Number(this.route.snapshot.paramMap.get("idSubsidio"));
  anulacion:any={};
  cargandoReporte:boolean=false;
  reporteUrl: string;
  modalOptionsPdf: NgbModalOptions;
  subsidio:Subsidio =new Subsidio();
  p1:boolean=false;
  p2:boolean=false;
  p3:boolean=false;

  constructor(
    private ngModal: NgbModal,
    private route: ActivatedRoute,
    private beneficiarioService: BeneficiarioService,
    private reporteBeneficiaria: ReporteBeneficiariaService,
    private subsidioService: SubsidioService,
    private router: Router,
    private embarazoService: EmbarazoService,
    private reporteResumenSubsidioService: ReporteResumenSubsidioService
  ) { 
    this.modalOptions = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "xl",
    }; 
    this.modalOptionsMd = {
      backdrop: "static",
      backdropClass: "customBackdrop",
      keyboard: false,
      size: "md",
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
    this.verificarSubsidio();
    this.getBeneficiario();
    this.obtenerEmbarazo();
  }

  verificarSubsidio(){
    this.subsidioService.verificarSubsidioProcesado(this.idSubsidio).subscribe((response)=>{      
      if(response==null){
        this.router.navigate(
          [`${this.urlDetalle}/${this.idpersona}/${this.idSubsidio}`]      
        );
      }
    });
  }

  getBeneficiario() {
    this.beneficiarioService.getBeneficiarioId(this.idpersona).subscribe((response) => {
      this.beneficiario = response.beneficiario;  
      this.beneficiario.menorDeEdadMensaje = response.menorDeEdadMensaje;
      this.beneficiario.edadPersona = response.edadPersona;
    });
  } 

  obtenerEmbarazo(){
    this.embarazoService.getEmbarazoIdSubsidio(this.idSubsidio).subscribe((response) => {
      this.subsidio = response.subsidio;
    });    
  }
  
  close() {
    this.ngModal.dismissAll();
  }

  anular(anularInscripcion) {
    this.tituloModal = "Anular Inscripción";   
    this.ngModal.open(anularInscripcion, this.modalOptionsMd);    
  }
  
  confirmarAnulacion(){
    this.subsidio.idSubsidio= this.idSubsidio;
    this.subsidioService.anularSubsidio(this.subsidio).subscribe((response) => {
      this.close();
      this.router.navigate(
        [`/gestionFormularioSubsidio`]      
      );
      Swal.fire('Correcto', 'Se anuló el registro', 'success');
    });
  }

  finalizarPrimeraHabilitacion(){
    this.subsidio.idSubsidio= this.idSubsidio;
    this.subsidioService.finalizarPrimeraHabilitacion(this.subsidio, this.idSubsidio).subscribe((response) => {
      this.close();
      this.router.navigate(
        [`${this.urlDetalle}/${this.idpersona}/${this.idSubsidio}`]      
      );
      Swal.fire('Correcto', 'La habilitación se finalizó correctamente', 'success');
    });
  }

  getCargarReporteResumen(resumenPdf) {
    this.ngModal.open(resumenPdf, this.modalOptionsPdf);
    this.cargandoReporte = true;
    this.tituloReporte = 'Reporte habilitación primer paquete'; 
    this.deleteHijoResumen();
  }

  deleteHijoResumen() {
    const removetag = document.getElementById('pdfVizualizadorResumen');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteResumen();
  }

  getReporteResumen() {
    
    this.reporteResumenSubsidioService.getReporteResumenSubsidioPdf(this.subsidio.idSubsidio).pipe(
      catchError(e => {
        Swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargandoReporte = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/pdf'});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargandoReporte = false;
      this.visualizarReporteResumen();
    });
  }

  visualizarReporteResumen() {
    const reporte = document.createElement('embed');
    reporte.setAttribute('style', 'display:block;');
    reporte.src = this.reporteUrl;
    reporte.type = 'application/pdf';
    reporte.width = '100%';
    reporte.height = '600px';
    document.getElementById('pdfVizualizadorResumen').appendChild(reporte);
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
    
    this.reporteBeneficiaria.getReporteBeneficiariaPdf(this.idpersona).pipe(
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
}
