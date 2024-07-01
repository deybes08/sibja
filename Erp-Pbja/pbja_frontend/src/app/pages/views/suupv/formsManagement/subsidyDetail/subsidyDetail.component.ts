import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { BehaviorSubject, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { default as Swal, default as swal } from 'sweetalert2';
import { bloquearRetrocesoNavegador, dfechaActual, fecha, formatofecha, formatohora } from '../../../../../config/constantes';
import { Embarazo } from '../../../../../entities/bja/embarazo';
import { Titular } from '../../../../../entities/bja/titular';
import { Departamento } from '../../../../../entities/departamento';
import { Municipio } from '../../../../../entities/municipio';
import { Provincia } from '../../../../../entities/provincia';
import { TipoArea } from '../../../../../entities/suppv/TipoArea';
import { Causa } from '../../../../../entities/suppv/causa.';
import { PaqueteHabilitado } from '../../../../../entities/suppv/paqueteHabilitado';
import { PaqueteHabilitadoDTO } from '../../../../../entities/suppv/paqueteHabilitadoDTO';
import { Subsidio } from '../../../../../entities/suppv/subsidio';
import { CentroSaludService } from '../../../services/centro-salud/centro-salud.service';
import { EmbarazoService } from '../../../services/embarazo/embarazo.service';
import { FirmaDigitalService } from '../../../services/firma-digital/firma-digital.service';
import { PaqueteHabilitadoService } from '../../../services/paquete-habilitado/paquete-habilitado.service';
import { PaqueteMigradoService } from '../../../services/paqueteMigrado/paqueteMigrado.service';
import { SubsidioService } from '../../../services/subsidio/subsidio.service';
import { BeneficiarioService } from '../../beneficiario/beneficiario.service';
import { CausaService } from '../../causa/causa.service';
import { ReporteBeneficiariaService } from '../../reporte/reporte-beneficiaria.service';
import { ReporteDetalleSubsidioService } from '../../reporte/reporte-detalle-subsidio.service';
import { ReporteTicketService } from '../../reporte/reporte-ticket.service';
import { TipoAreaService } from '../../tipo-area/tipo-area.service';
import { JacobitusDTO } from '../../../../../entities/suppv/jacobitusDTO';
import { NgForm } from '@angular/forms';
import { EntregaPaqueteService } from '../../../services/entrega-paquete/entrega-paquete.service';
import { EntregaPaqueteDTO } from '../../../../../entities/suppv/entregaPaqueteDTO';
import { PuntoDistribucionService } from '../../punto-distribucion/punto-distribucion.service';
import { PuntoDistribucionSedem } from '../../../../../entities/suppv/puntoDistribucionSedem';

@Component({
  selector: 'app-subsidyDetail',
  templateUrl: './subsidyDetail.component.html',
  styleUrls: ['./subsidyDetail.component.css'],
  styles: [
    `nz-select {
      width: 100%;
    }`
  ]
})
export class SubsidyDetailComponent implements OnInit {

  tituloPanel: string = 'Detalle SUPPV';
  tituloModalPaquete: string = 'Nuevo paquete';
  tituloFinalizarSubsidio: string = 'Graduación';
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
  causa: Causa;
  establecimientos:any=[];
  nuevoPaqueteForm:any={};
  paqueteHabilitadoDTO:PaqueteHabilitadoDTO=new PaqueteHabilitadoDTO();
  jacobitusDTO:JacobitusDTO= new JacobitusDTO();
  fechaControlCorrecta:boolean = true;
  tipoAreas: TipoArea[];
  aceptar: boolean = false;
  causasGraduacion:any;
  externo_nuevo:boolean=false;
  isLoading_nuevo = false;
  searchChange$ = new BehaviorSubject('');
  establecimientosExternos: any = [];
  isLoading_editar = false;
  externo_editar:boolean=false;
  cargandoDataBeneficiario:boolean=false;
  cargandoDataSubsidio:boolean=false;
  paqueteMigradoData:any={};

  /*firma digital */
  firmaHabilitada:number;
  procesoFirma:number=0;
  firmando:boolean=false;
  pin:string='';
  envioFirma:boolean=false;
  /* fin firma digital*/

  formularioEnviado = false;

  dDeliverPackageDTO:EntregaPaqueteDTO = new EntregaPaqueteDTO();
  dSedemDistributionPoint:PuntoDistribucionSedem[]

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
    private centroSaludService: CentroSaludService,
    private tipoAreaService: TipoAreaService,
    private reporteDetalleSubsidioService: ReporteDetalleSubsidioService,
    private firmaDigitalService:FirmaDigitalService,
    private paqueteMigradoService: PaqueteMigradoService,
    private entregaPaqueteService: EntregaPaqueteService,
    private puntoDistribucionService: PuntoDistribucionService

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
    bloquearRetrocesoNavegador();
    this.getBeneficiario();
    this.obtenerEmbarazo();
    this.obtenerPaquete();
    this.getTipoAreaActivos();
    this.firmaHabilitada = Number(localStorage.getItem('x-fd-bja'));
  }

  getBeneficiario() {
      this.cargandoDataBeneficiario=true;
      this.beneficiarioService.getBeneficiarioId(this.idpersona).subscribe((response) => {
        this.beneficiario = response.beneficiario;
        this.beneficiario.menorDeEdadMensaje = response.menorDeEdadMensaje;
        this.beneficiario.edadPersona = response.edadPersona;
        this.cargandoDataBeneficiario=false;
      });
  }

  getCausas() {
    this.causaService.getAllCausaActivos("SUSPENCION").subscribe((response) => {
      this.causas = response;
    });
  }

  getCausasGraduacion() {
    this.causaService.getAllCausaActivos("GRADUACION").subscribe((response) => {
      this.causasGraduacion = response;
    });
  }

  obtenerEmbarazo(){
    this.cargandoDataSubsidio=true;
    this.embarazoService.getEmbarazoDetalleIdSubsidio(this.idSubsidio).subscribe((response) => {
      this.embarazo = response.embarazo;
      this.subsidio = response.subsidio;
      this.titular = response.titular;
      this.municipio = response.municipio;
      this.provincia = response.provincia;
      this.departamento = response.departamento;
      this.cargandoDataSubsidio=false;
    });
  }

  obtenerPaquete(){
    this.paqueteHabilitadoService.getPaqueteHablitado(this.idSubsidio).subscribe((response) => {
      this.paqueteHabilitado = response.paquetesHabilitado;
    });
  }

  calcularFechaVigente(id, fechaControl){
    let fControl  = new Date(fechaControl);
    let fDesde = new Date(this.paquete.fechaDesde);
    let fHasta = new Date(this.paquete.fechaHasta);
    //if((fControl.getTime() == fDesde.getTime() || fControl > fDesde ) && (fControl.getTime() == fHasta.getTime() || fControl < fHasta)) {
      this.fechaControlCorrecta = true;
    //} else {
      //this.fechaControlCorrecta = false;
    //}
    if(id!=undefined && fechaControl!=undefined){
      this.paqueteHabilitadoService.calcularFechaVigencia(id, fechaControl).subscribe((response) => {
        this.paquete.fechaVigente = response.fechaVigente;
        this.nuevoPaqueteForm.fechaVigente= response.fechaVigente;
      });
    }
  }

  editarPaquete(paquete, mPaquete) {
    this.aceptar= false;
    this.listarEstablecimientos();
    this.tituloModalPaquete = 'Edición del paquete';
    this.paquete = paquete;
    this.externo_editar=false;
    if(this.paquete.idCentroSaludExterno!=0){
      this.externo_editar=true;
      this.centroSaludService.findByIdList(this.paquete.idCentroSaludExterno).subscribe((response) => {
        this.establecimientosExternos = response;
      });
    }
    this.ngModal.open(mPaquete, this.modalOptions);
    this.calcularFechaVigente(paquete.tipoArea.idParametrica, paquete.controlSubsidio.fechaControl);
  }

  nPaquete(paquete, mPaquete) {
    this.formularioEnviado = false;

    if(this.firmaHabilitada==1){
      this.firmaDigitalService.verificarStatus().subscribe((response)=>{
        if(response.finalizado){
          this.procesoFirma=0;
          this.firmando=false; 
          this.activarModalNuevoPaquete(paquete, mPaquete);
          this.firmaDigitalService.verificarSmartCardConectado().subscribe((response)=>{
            if(!response.datos.connected){
              console.log('Smart Card no conectado');
            }else{
              console.log('Smart Card Conectado');
            }
          });
        }
      });
    }else{
      this.activarModalNuevoPaquete(paquete, mPaquete);
    }    
  }

  activarModalNuevoPaquete (paquete, mPaquete){
    this.aceptar= false;
    this.paquete=new PaqueteHabilitado();
    this.listarEstablecimientos();
    this.getTipoAreaActivos();
    this.tituloModalPaquete = 'Nuevo paquete';
    this.paquete = paquete;
    this.nuevoPaqueteForm={};
    this.ngModal.open(mPaquete, this.modalOptions);
  }

  finalizarSubsidio(mFinalizar) {
    this.getCausasGraduacion();
    this.ngModal.open(mFinalizar, this.modalOptions);
  }

  suspenderSubsidio(mSuspender) {
    this.causa = null;
    this.getCausas();
    this.ngModal.open(mSuspender, this.modalOptions);
  }

  listarEstablecimientos(){
    this.establecimientos = [];
    this.centroSaludService.getCentrosSaludAll().subscribe((response)=>{
      this.establecimientos = response;
    });
  }

  guardar(form: NgForm){
    this.paqueteHabilitadoDTO.fechaVigente=this.nuevoPaqueteForm.fechaVigente;
    this.paqueteHabilitadoDTO.idCentroSalud= this.nuevoPaqueteForm.idCentroSalud;
    this.paqueteHabilitadoDTO.idPersona=this.idpersona;
    this.paqueteHabilitadoDTO.idSubsidio= this.idSubsidio;
    this.paqueteHabilitadoDTO.idParametrica=this.nuevoPaqueteForm.idParametrica;
    this.paqueteHabilitadoDTO.numeroPaquete= this.paquete.numeroPaquete;
    this.paqueteHabilitadoDTO.fechaControl= this.nuevoPaqueteForm.fechaControl;

    this.paqueteHabilitadoDTO.idCentroSaludExterno=this.nuevoPaqueteForm.idCentroSaludExterno;
    if(!this.externo_nuevo){
      this.paqueteHabilitadoDTO.idCentroSaludExterno=0;
    }

    if (!this.formularioEnviado) {
      if(this.firmaHabilitada==0){
        this.paqueteHabilitadoService.createPaqueteHabilitadoDetalleValidacion(this.paqueteHabilitadoDTO).subscribe((response)=>{
          this.close();
          this.obtenerPaquete();
          Swal.fire('Correcto', 'Se registró correctamente', 'success');
        });
      }else{
          this.firmando=true;
          this.procesoFirma=2;   
      }
      this.formularioEnviado = true;
    }

  }

  firmar(){
    this.envioFirma=true;
    this.firmaDigitalService.firmar(this.paqueteHabilitadoDTO).subscribe((response)=>{  
      let idPaqueteHabilitado = response.id;
      let data = {
        pdf: response.ticket,
        pin: this.pin
      }
      this.firmaDigitalService.firmarJacobitus(data).subscribe((response)=>{  
        let pdf_firmado = response.datos.pdf_firmado;

        this.jacobitusDTO = {
          idPaqueteHabilitado,
          pdf: pdf_firmado
        }
        this.firmaDigitalService.subirPdfFirmado(this.jacobitusDTO).subscribe((response)=>{  
           
          let fileblob = this.b64toBlob(pdf_firmado, 'application/pdf');
          this.reporteUrl = window.URL.createObjectURL(fileblob);
          this.visualizarReporte();
          this.procesoFirma=3;
          this.envioFirma=false;
          this.obtenerPaquete();
          this.pin = '';
        });
       
      });

    });
  }

  b64toBlob (b64Data, contentType='', sliceSize=512) {
    const byteCharacters = atob(b64Data);
    const byteArrays = [];

    for (let offset = 0; offset < byteCharacters.length; offset += sliceSize) {
      const slice = byteCharacters.slice(offset, offset + sliceSize);

      const byteNumbers = new Array(slice.length);
      for (let i = 0; i < slice.length; i++) {
        byteNumbers[i] = slice.charCodeAt(i);
      }

      const byteArray = new Uint8Array(byteNumbers);
      byteArrays.push(byteArray);
    }

    const blob = new Blob(byteArrays, {type: contentType});
    return blob;
  }

  guardarCambios(){
    this.paqueteHabilitadoDTO.idPaqueteHabilitado= this.paquete.idPaqueteHabilitado;
    this.paqueteHabilitadoDTO.fechaVigente=this.paquete.fechaVigente;
    this.paqueteHabilitadoDTO.idCentroSalud= this.paquete.asignacionCentroSalud.centroSalud.idCentroSalud;
    this.paqueteHabilitadoDTO.idPersona=this.idpersona;
    this.paqueteHabilitadoDTO.idSubsidio= this.idSubsidio;
    this.paqueteHabilitadoDTO.idParametrica = this.paquete.tipoArea.idParametrica;
    this.paqueteHabilitadoDTO.numeroPaquete= this.paquete.numeroPaquete;
    this.paqueteHabilitadoDTO.fechaControl= this.paquete.controlSubsidio.fechaControl;

    this.paqueteHabilitadoDTO.idCentroSaludExterno=this.paquete.idCentroSaludExterno;
    if(!this.externo_editar){
      this.paqueteHabilitadoDTO.idCentroSaludExterno=0;
    }

    this.paqueteHabilitadoService.updatePaqueteHabilitadoValidacion(this.paqueteHabilitadoDTO).subscribe((response)=>{
      this.close();
      this.obtenerPaquete();
      Swal.fire('Correcto', 'Se actualizó correctamente', 'success');
    });
  }

  getCargarReporte(mPdf,item) {
    //console.log('repo');
    if(!item.firmado){
      this.ngModal.open(mPdf, this.modalOptions);
      this.cargandoReporte = true;
      this.deletehijo(item.idPaqueteHabilitado);
    }else{
      this.ngModal.open(mPdf, this.modalOptions);
      this.cargandoReporte = true;
      this.firmaDigitalService.obtenerPdfFirmado(item.idPaqueteHabilitado).subscribe((response)=>{
        //console.log(response);
        let data = response.pdf_firmado;
        let fileblob = this.b64toBlob(data, 'application/pdf');
        this.reporteUrl = window.URL.createObjectURL(fileblob);      
        this.visualizarReporte(); 
        this.cargandoReporte = false;
      });           
    }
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
    this.tituloReporte = 'Datos Beneficiaria';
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
    this.tituloReporte = 'Reporte ticket subsidio';    
    this.reporteTicketService.getReporteTicketSubsidioPdf(idPaqueteHabilitado, this.subsidio.idSubsidio).pipe(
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
        [`/administradorSuppv/${this.idpersona}/''`]
      );
    });
  }

  suspender(){
    this.subsidioService.suspenderSubsidio(this.subsidio, this.causa.idParametrica).subscribe((response) => {
      this.close();
      swal.fire('Suspendido', `El subsidio actual fue suspendido correctamente`, 'success');
      this.router.navigate(
        [`/administradorSuppv/${this.idpersona}/''`]
      );
    });
  }

  getTipoAreaActivos() {
    this.tipoAreas = [];
    this.tipoAreaService.getAllTipoAreaActivos().subscribe((response) => {
      this.tipoAreas = response;
    });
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

  buscaCentroSalud(e){
    if(e.length>2){
      this.isLoading_nuevo = true;
      this.isLoading_editar = true;
      this.searchChange$.next(e);
      this.centroSaludService.searchByDescripcion(e).subscribe((response) => {
        this.establecimientosExternos = response;
        this.isLoading_nuevo = false;
        this.isLoading_editar = false;
      });
    }
  }

  verDatosMigrados(dataMigrada, item){
    this.ngModal.open(dataMigrada, this.modalOptions);
    this.cargandoReporte=true;
    this.paqueteMigradoService.getPaqueteHabilitado(item.controlSubsidio.idControlSubsidio).subscribe((response) => {
      this.paqueteMigradoData= JSON.parse(response.datosMigracion);
      this.cargandoReporte=false;
    });
  }

  verificarMigrado(medico){
    if(`${medico.nombres} ${medico.primerApellido} ${medico.segundoApellido}` == 'MEDICO  MIGRADOR null' ){
      return true;
    }else{
      return false;
    }
  }

  listarPuntosDistribucion(){
    this.dSedemDistributionPoint = [];
    this.puntoDistribucionService.getAllPuntosDistribucion().subscribe((response)=>{
      this.dSedemDistributionPoint = response;
    });
  }

  deliverPackage (paquete, ePackage){
    this.aceptar= false;
    this.tituloModalPaquete = 'Entregar paquete'

    this.listarPuntosDistribucion();;
    this.paquete=new PaqueteHabilitado();
    this.paquete = paquete;    
    this.paquete.fechaHasta = new Date(dfechaActual);

    this.dDeliverPackageDTO=new EntregaPaqueteDTO();
    this.dDeliverPackageDTO.idPaqueteHabilitado = this.paquete.idPaqueteHabilitado;
    this.dDeliverPackageDTO.horaEntrega = formatohora(new Date);
    this.dDeliverPackageDTO.nroDistribucion = 1010011010;
    this.dDeliverPackageDTO.entregadoBrigada = false;

    this.ngModal.open(ePackage, this.modalOptions);
  }

  registerDeliveryPackage(){

    this.entregaPaqueteService.entregarPaquete(this.dDeliverPackageDTO).subscribe((response)=>{
      this.close();
      this.obtenerPaquete();
      Swal.fire('Correcto', 'Se registro correctamente', 'success');
    });
  }

}
