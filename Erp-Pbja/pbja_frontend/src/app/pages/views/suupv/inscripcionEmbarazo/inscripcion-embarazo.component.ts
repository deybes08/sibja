import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Inscripcion } from '../../../../entities/bja/inscripcion';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';
import Swal from 'sweetalert2';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { ReporteBeneficiariaService } from '../reporte/reporte-beneficiaria.service';

@Component({
  selector: 'app-inscripcion-embarazo',
  templateUrl: './inscripcion-embarazo.component.html',
  styleUrls: ['./inscripcion-embarazo.component.css']
})
export class InscripcionEmbarazoComponent implements OnInit {

  tituloPanel: string = "Habilitación Embarazo";
  url: string = "/registroControlPaquete";
  urlVolver: any='/administradorSuppv';  
  embarazoEncontrado:boolean=false;
  inscripcion: Inscripcion= new Inscripcion();
  verCronograma:boolean=false;
  beneficiario: any;
  modalOptions: NgbModalOptions;
  tituloModal:string='Datos Beneficiaria';
  embarazos: any=[];
  cronograma:any=[];
  idpersona:number=Number(this.route.snapshot.paramMap.get("idpersona"));
  cargandoReporte:boolean=false;
  reporteUrl: string;
  modalOptionsPdf: NgbModalOptions;

  constructor(
    private ngModal: NgbModal,
    private route: ActivatedRoute,
    private beneficiarioService: BeneficiarioService,
    private reporteBeneficiaria: ReporteBeneficiariaService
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
    this.getBeneficiario();
    this._listarEmbarazos();
  }

  getBeneficiario() {
    this.beneficiarioService.getBeneficiarioId(this.idpersona).subscribe((response) => {
      this.beneficiario = response.beneficiario;  
      this.beneficiario.menorDeEdadMensaje = response.menorDeEdadMensaje;
      this.beneficiario.edadPersona = response.edadPersona;
    });
  } 

  _listarEmbarazos(){
    this.embarazos = [
      {idEmbarazo:1, numero_embarazo:2, fecha_inscripcion:'2011-07-01', fecha_ultima_menstruacion:'2010-11-20', fecha_ultimo_parto:'', talla:'150', tipo_embarazo:'', fecha_ultimo_control:'2011-10-20'},
      {idEmbarazo:2, numero_embarazo:3, fecha_inscripcion:'2020-10-25', fecha_ultima_menstruacion:'2020-07-01', fecha_ultimo_parto:'', talla:'150', tipo_embarazo:'', fecha_ultimo_control:'2020-08-15'},
    ]
  }

  _generarCronograma(){
    this.cronograma = [
      {"paquete": 1, "desde": "01/07/2011", "fechaControl": "", "hasta": "05/04/2017"},
      {"paquete": 2, "desde": "01/07/2011", "fechaControl": "", "hasta": "05/04/2017"},
      {"paquete": 3, "desde": "01/07/2011", "fechaControl": "", "hasta": "05/04/2017"},
      {"paquete": 4, "desde": "01/07/2011", "fechaControl": "20/11/2010", "hasta": "05/04/2017"}
    ]
  }
 
  elegirEmbarazo(item){
    this.embarazoEncontrado= true;
    this.inscripcion= item;
  }

  cancelarEmbarazoElegido(){
    this.embarazoEncontrado= false;
    this.verCronograma=false;
  }

  verificarFechaControl(){
    this.verCronograma=true;
    this._generarCronograma();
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
