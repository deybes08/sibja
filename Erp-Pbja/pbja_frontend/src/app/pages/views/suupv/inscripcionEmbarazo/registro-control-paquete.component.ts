import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';
import Swal from 'sweetalert2';
import { CentroSaludService } from '../../services/centro-salud/centro-salud.service';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { ReporteBeneficiariaService } from '../reporte/reporte-beneficiaria.service';

@Component({
  selector: 'app-registro-control-paquete',
  templateUrl: './registro-control-paquete.component.html',
  styleUrls: ['./registro-control-paquete.component.css']
})
export class RegistroControlPaqueteComponent implements OnInit {

  tituloPanel: string = "Registro de Control y Paquete";
  url: string = "/personaAutorizada";
  urlVolver: any='/inscripcionEmbarazo'; 
  inscripcion: any={};
  establecimientos: any = [];
  beneficiario:any;
  modalOptions: NgbModalOptions;
  modalOptionsMd: NgbModalOptions;
  tituloModal:string;
  idpersona:number=Number(this.route.snapshot.paramMap.get("idpersona"));
  anulacion:any={};
  cargandoReporte:boolean=false;
  reporteUrl: string;
  modalOptionsPdf: NgbModalOptions;

  constructor(
    private ngModal: NgbModal,
    private route: ActivatedRoute,
    private beneficiarioService: BeneficiarioService,
    private centroSaludService: CentroSaludService,
    private reporteBeneficiaria: ReporteBeneficiariaService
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
    this._obtenerEmbarazo();
    this.listarEstablecimientos();
    this.inscripcion.numero_formulario = 897411;
    this.getBeneficiario();
  }

  getBeneficiario() {
    this.beneficiarioService.getBeneficiarioId(this.idpersona).subscribe((response) => {
      this.beneficiario = response.beneficiario;  
      this.beneficiario.menorDeEdadMensaje = response.menorDeEdadMensaje;
      this.beneficiario.edadPersona = response.edadPersona;
    });
  }    

  _obtenerEmbarazo(){
    this.inscripcion = {idEmbarazo:1, numero_embarazo:2, fecha_inscripcion:'2011-07-01', fecha_ultima_menstruacion:'2010-11-20', fecha_ultimo_parto:'', talla:'150', tipo_embarazo:'', fecha_ultimo_control:'2011-10-20'};
  }

  listarEstablecimientos(){
    this.centroSaludService.getCentrosSaludAsignadosMedico().subscribe((response)=>{      
      this.establecimientos = response;

    });
  }
  
  anular(anularInscripcion) {
    this.tituloModal = "Anular Inscripción";   
    this.ngModal.open(anularInscripcion, this.modalOptionsMd);    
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
