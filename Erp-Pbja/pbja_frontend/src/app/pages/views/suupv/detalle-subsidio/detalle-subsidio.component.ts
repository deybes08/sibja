import { Component, OnInit } from '@angular/core';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Paquete } from '../../../../entities/suppv/paquete';
import { Subsidio } from '../../../../entities/suppv/subsidio';
import { ReporteTicketService } from '../reporte/reporte-ticket.service';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';
import Swal from 'sweetalert2';
import { ActivatedRoute, Router } from '@angular/router';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { ReporteBeneficiariaService } from '../reporte/reporte-beneficiaria.service';
import { EmbarazoService } from '../../services/embarazo/embarazo.service';
import { Embarazo } from '../../../../entities/bja/embarazo';
import { Titular } from '../../../../entities/bja/titular';
import { SubsidioService } from '../../services/subsidio/subsidio.service';
import swal from 'sweetalert2';
import { PaqueteHabilitadoService } from '../../services/paquete-habilitado/paquete-habilitado.service';
import { CausaService } from '../causa/causa.service';
import { Causa } from '../../../../entities/suppv/causa.';
import { Municipio } from '../../../../entities/municipio';
import { Provincia } from '../../../../entities/provincia';
import { Departamento } from '../../../../entities/departamento';
import { CentroSaludService } from '../../services/centro-salud/centro-salud.service';
import { PaqueteHabilitado } from '../../../../entities/suppv/paqueteHabilitado';
import { PaqueteHabilitadoDTO } from '../../../../entities/suppv/paqueteHabilitadoDTO';

@Component({
  selector: 'app-detalle-subsidio',
  templateUrl: './detalle-subsidio.component.html',
  styleUrls: ['./detalle-subsidio.component.css']
})
export class DetalleSubsidioComponent implements OnInit {

  tituloPanel: string = 'Detalle Subsidio';
  tituloModalPaquete: string = 'Nuevo paquete';
  tituloFinalizarSubsidio: string = 'Finalizar subsidio'; 
  tituloSuspenderSubsidio: string = 'Causales de baja';
  reporteUrl: string;
  tituloReporte: string = 'Reporte ticket subsidio';
  embarazo:Embarazo=new Embarazo();
  paquete: PaqueteHabilitado;
  subsidio: Subsidio = new Subsidio();
  titular: Titular = new Titular();
  municipio : Municipio = new Municipio();
  provincia : Provincia = new Provincia();
  departamento : Departamento = new Departamento();
  modalOptions: NgbModalOptions;
  modalOptionsPdf: NgbModalOptions;
  cargandoReporte: boolean = false;
  idpersona:number=Number(this.route.snapshot.paramMap.get("idpersona"));
  idSubsidio:number=Number(this.route.snapshot.paramMap.get("idSubsidio"));
  beneficiario:any;
  tituloModal:string = 'Ver Datos Beneficiaria';
  urlVolver: string='/administradorSuppv'; 
  urlcambiarTitular:string='/cambiarTitular';
  lugar:any={};
  paqueteHabilitado: any=[];
  causas: any;
  causa: Causa=new Causa();
  establecimientos:any=[];
  nuevoPaqueteForm:any={};
  paqueteHabilitadoDTO:PaqueteHabilitadoDTO=new PaqueteHabilitadoDTO();
  fechaControlCorrecta:boolean=false;

  constructor(
    private ngModal:NgbModal,
    private reporteTicketService: ReporteTicketService,
    private route: ActivatedRoute,
    private router: Router,
    private beneficiarioService: BeneficiarioService,
    private reporteBeneficiaria: ReporteBeneficiariaService,
    private embarazoService: EmbarazoService,
    private subsidioService: SubsidioService,
    private paqueteHabilitadoService: PaqueteHabilitadoService,
    private causaService: CausaService,
    private centroSaludService: CentroSaludService

  ) {
    this.modalOptions= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',      
      keyboard: false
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
    this.obtenerEmbarazo();
    this.obtenerPaquete();
  }

  getBeneficiario() {
      this.beneficiarioService.getBeneficiarioId(this.idpersona).subscribe((response) => {     
      this.beneficiario = response.beneficiario;  
      this.beneficiario.menorDeEdadMensaje = response.menorDeEdadMensaje;
      this.beneficiario.edadPersona = response.edadPersona;
    });
  } 

  getCausas() {
    this.causaService.getAllCausaActivos().subscribe((response) => {     
      this.causas = response;
    });
  } 

  obtenerEmbarazo(){
    this.embarazoService.getEmbarazoDetalleIdSubsidio(this.idSubsidio).subscribe((response) => {
      this.embarazo = response.embarazo;
      this.subsidio = response.subsidio;
      this.titular = response.titular;
      this.municipio = response.municipio;
      this.provincia = response.provincia;
      this.departamento = response.departamento;
    });    
  }

  obtenerPaquete(){
    this.paqueteHabilitadoService.getPaqueteHablitado(this.idSubsidio).subscribe((response) => {      
      this.paqueteHabilitado = response.paquetesHabilitado;
    });    
  }

  calcularFechaVigente(id, fechaControl){
    if(id!=undefined && fechaControl!=undefined){
      if(1==1){
        this.fechaControlCorrecta=true;
      }else{
        this.fechaControlCorrecta=false;
      }
      this.paqueteHabilitadoService.calcularFechaVigencia(id, fechaControl).subscribe((response) => {
        this.paquete.fechaVigente = response.fechaVigente;
        this.nuevoPaqueteForm.fechaVigente= response.fechaVigente;
      });
    }           
  }

  editarPaquete(paquete, mPaquete) {
    this.paquete=new PaqueteHabilitado();
    this.listarEstablecimientos();        
    this.tituloModalPaquete = 'Edición del paquete';
    this.paquete = paquete;  
    this.ngModal.open(mPaquete, this.modalOptions);   
  }

  nPaquete(paquete, mPaquete) {
    this.paquete=new PaqueteHabilitado();
    this.listarEstablecimientos();    
    this.tituloModalPaquete = 'Nuevo paquete';
    this.paquete = paquete; 
    this.nuevoPaqueteForm={};
    this.nuevoPaqueteForm.idCentroSalud=0;
    this.ngModal.open(mPaquete, this.modalOptions);
  }

  finalizarSubsidio(mFinalizar) {
    this.ngModal.open(mFinalizar, this.modalOptions);
  }

  suspenderSubsidio(mSuspender) {
    this.getCausas();
    this.ngModal.open(mSuspender, this.modalOptions);
  }

  listarEstablecimientos(){
    this.centroSaludService.getCentrosSaludAsignadosMedico().subscribe((response)=>{   
      this.establecimientos = response;
    });
  }

  guardar(){
    this.paqueteHabilitadoDTO.fechaVigente=this.nuevoPaqueteForm.fechaVigente;
    this.paqueteHabilitadoDTO.idCentroSalud= this.nuevoPaqueteForm.idCentroSalud;
    this.paqueteHabilitadoDTO.idPersona=this.idpersona;
    this.paqueteHabilitadoDTO.idSubsidio= this.idSubsidio;
    this.paqueteHabilitadoDTO.id_tipo_paquete=this.nuevoPaqueteForm.id_tipo_paquete;
    this.paqueteHabilitadoDTO.numeroPaquete= this.paquete.numeroPaquete;
    this.paqueteHabilitadoDTO.fechaControl= this.nuevoPaqueteForm.fechaControl;
    
    this.paqueteHabilitadoService.createPaqueteHabilitadoDetalle(this.paqueteHabilitadoDTO).subscribe((response)=>{        
      this.close();
      this.obtenerPaquete();
      Swal.fire('Correcto', 'Se registró correctamente', 'success');
    });
  }

  guardarCambios(){
    this.paqueteHabilitadoDTO.idPaqueteHabilitado= this.paquete.idPaqueteHabilitado;
    this.paqueteHabilitadoDTO.fechaVigente=this.paquete.fechaVigente;
    this.paqueteHabilitadoDTO.idCentroSalud= this.paquete.asignacionCentroSalud.centroSalud.idCentroSalud;
    this.paqueteHabilitadoDTO.idPersona=this.idpersona;
    this.paqueteHabilitadoDTO.idSubsidio= this.idSubsidio;
    this.paqueteHabilitadoDTO.id_tipo_paquete=this.paquete.tipoPaquete.idTipoPaquete;
    this.paqueteHabilitadoDTO.numeroPaquete= this.paquete.numeroPaquete;
    this.paqueteHabilitadoDTO.fechaControl= this.paquete.controlSubsidio.fechaControl;

    this.paqueteHabilitadoService.updatePaqueteHabilitado(this.paqueteHabilitadoDTO).subscribe((response)=>{ 
      this.close();
      this.obtenerPaquete();
      Swal.fire('Correcto', 'Se actualizó correctamente', 'success');
    });
  }

  //
  getCargarReporte(mPdf,idPaqueteHabilitado) {
    this.ngModal.open(mPdf, this.modalOptionsPdf);
    this.cargandoReporte = true;
    this.deletehijo(idPaqueteHabilitado);
  }

  deletehijo(idPaqueteHabilitado) {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteTicketSubsidio(idPaqueteHabilitado);
  }

  getCargarReporteBeneficiaria(mPdfBeneficiaria) {
    this.ngModal.open(mPdfBeneficiaria, this.modalOptionsPdf);
    this.cargandoReporte = true;
    this.deletehijoBeneficiaria();
  }

  deletehijoBeneficiaria() {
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

  getReporteTicketSubsidio(idPaqueteHabilitado) {    
    this.reporteTicketService.getReporteTicketSubsidioPdf(idPaqueteHabilitado).pipe(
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
    this.fechaControlCorrecta=false;
    this.ngModal.dismissAll();
  }

  finalizar(){
    this.subsidioService.finalizarSubsidio(this.subsidio, 'FINALIZADO').subscribe((response) => {   
      this.close();
      swal.fire('Finalizado', `El subsidio actual fue finalizado correctamente`, 'success');
      this.router.navigate(
        [`/administradorSuppv/${this.idpersona}`]      
      );      
    });  
  }

  suspender(){
    this.subsidioService.suspenderSubsidio(this.subsidio, this.causa.idParametrica).subscribe((response) => {   
      this.close();
      swal.fire('Suspendido', `El subsidio actual fue suspendido correctamente`, 'success');
      this.router.navigate(
        [`/administradorSuppv/${this.idpersona}`]      
      );      
    });  
  }

}
