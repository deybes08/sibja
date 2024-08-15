import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { catchError } from 'rxjs/operators';
import { BehaviorSubject, throwError } from 'rxjs';
import Swal from 'sweetalert2';
import { CentroSaludService } from '../../../services/centro-salud/centro-salud.service';
import { BeneficiarioService } from '../../beneficiario/beneficiario.service';
import { ReporteBeneficiariaService } from '../../reporte/reporte-beneficiaria.service';
import { EmbarazoService } from '../../../services/embarazo/embarazo.service';
import { Embarazo } from '../../../../../entities/bja/embarazo';
import { TipoEmbarazo } from '../../../../../entities/suppv/tipoEmbarazo';
import { SubsidioService } from '../../../services/subsidio/subsidio.service';
import { Subsidio } from '../../../../../entities/suppv/subsidio';
import { PaqueteHabilitadoDTO } from '../../../../../entities/suppv/paqueteHabilitadoDTO';
import { PaqueteHabilitadoService } from '../../../services/paquete-habilitado/paquete-habilitado.service';
import { ControlSubsidio } from '../../../../../entities/suppv/controlSubsidio';
import { CronograGestacionalService } from '../../../services/cronograma-gestacional/cronograma-gestacional.service';
import { TipoAreaService } from '../../tipo-area/tipo-area.service';
import { TipoArea } from '../../../../../entities/suppv/TipoArea';
import { bloquearRetrocesoNavegador } from '../../../../../config/constantes';
import { NgForm } from '@angular/forms';
import { PaqueteMigrado } from '../../../../../entities/suppv/paqueteMigrado';
import { PaqueteMigradoService } from '../../../services/paqueteMigrado/paqueteMigrado.service';

@Component({
  selector: 'app-registrationControlPackage',
  templateUrl: './registrationControlPackage.component.html',
  styleUrls: ['./registrationControlPackage.component.css'],
  styles: [
    `nz-select {
      width: 100%;
    }`
  ]
})
export class RegistrationControlPackageComponent implements OnInit {

  tituloPanel: string = "Registro de Control y Paquete";
  url: string = "/personaAutorizada";
  urlVolver: any='/inscripcionEmbarazo'; 
  embarazo: Embarazo=new Embarazo();
  tipoEmbarazo: TipoEmbarazo = new TipoEmbarazo();
  paqueteHabilitadoDTO:PaqueteHabilitadoDTO =new PaqueteHabilitadoDTO();
  establecimientos: any = [];
  establecimientosExternos: any = [];
  beneficiario:any;
  modalOptions: NgbModalOptions;
  modalOptionsMd: NgbModalOptions;
  tituloModal:string;
  idpersona:number=Number(this.route.snapshot.paramMap.get("idpersona"));
  idSubsidio:number=Number(this.route.snapshot.paramMap.get("idSubsidio"));
  idControlSubsidio:number=Number(this.route.snapshot.paramMap.get("idControlSubsidio"));
  anulacion:any={};
  cargandoReporte:boolean=false;
  reporteUrl: string;
  modalOptionsPdf: NgbModalOptions;
  tiposEmbarazos: TipoEmbarazo[];
  subsidio:Subsidio =new Subsidio();
  controlSubsidio:ControlSubsidio= new ControlSubsidio();
  rangoPaquete: any={};
  tipoAreas: TipoArea[];
  tituloReporte: string = 'DATOS DE LA BENEFICIARIA';
  externo:boolean=false;
  isLoading = false;
  searchChange$ = new BehaviorSubject('');
  
  formularioEnviado = false;

  dpaqueteMigrado: PaqueteMigrado = new PaqueteMigrado();

  constructor(
    private ngModal: NgbModal,
    private route: ActivatedRoute,
    private router: Router,
    private beneficiarioService: BeneficiarioService,
    private centroSaludService: CentroSaludService,
    private reporteBeneficiaria: ReporteBeneficiariaService,
    private embarazoService: EmbarazoService,
    private subsidioService: SubsidioService,
    private paqueteHabilitadoService: PaqueteHabilitadoService,
    private cronogramaService: CronograGestacionalService,
    private tipoAreaService: TipoAreaService,
    private paqueteMigradoService: PaqueteMigradoService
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
    this.getBeneficiario();
    this.obtenerEmbarazo();
    this.listarEstablecimientos();    
    this.obtenerRangoPaquete();
    this.getTipoAreaActivos();
    this.paqueteHabilitadoDTO.idCentroSalud=0;
    this.paqueteHabilitadoDTO.idParametrica=0;
  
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
      this.embarazo = response.embarazo;
      this.tipoEmbarazo = response.embarazo.tipoEmbarazo;
      this.subsidio = response.subsidio;
    });    
  }

  obtenerRangoPaquete(){
    this.cronogramaService.getRangoPaquete(this.idSubsidio).subscribe((response) => {
      this.rangoPaquete = response[0];
    });    
  }

  listarEstablecimientos(){
    this.centroSaludService.getCentrosSaludAll().subscribe((response)=>{   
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

  confirmarAnulacion(){
    this.subsidioService.anularSubsidio(this.subsidio).subscribe((response) => {
      this.close();
      this.router.navigate(
        [`/gestionFormularioSubsidio`]      
      );
      Swal.fire('Correcto', 'Se anuló el registro', 'success');
    });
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

  getSubsidio() {
    this.subsidioService.getSubsidio(this.idSubsidio).subscribe((response) => {
      this.subsidio = response;  
    });    
  } 

  calcularFechaVigente(){
    this.paqueteHabilitadoService.calcularFechaVigencia(this.paqueteHabilitadoDTO.idParametrica, this.rangoPaquete.fechaControl).subscribe((response) => {
      this.paqueteHabilitadoDTO.fechaVigente = response.fechaVigente;
    });       
  }

  registrarPaquete(form: NgForm){
    this.paqueteHabilitadoDTO.idControlSubsidio= this.idControlSubsidio;
    this.paqueteHabilitadoDTO.idPersona= this.idpersona;
    this.paqueteHabilitadoDTO.idSubsidio = this.idSubsidio;
    if(this.externo==false){
      this.paqueteHabilitadoDTO.idCentroSaludExterno=0;     
    }

    if (!this.formularioEnviado) {
      this.paqueteHabilitadoService.createPaqueteHabilitadoValidacion(this.paqueteHabilitadoDTO).subscribe((response) => {
        console.log('create Paquete',response)
        this.registrarPaqueteMigrado(response.paqueteHabilitado);
      });
      this.formularioEnviado = true;
    }
    
  }

  registrarPaqueteMigrado(paqueteHabilitado){
    this.dpaqueteMigrado = new PaqueteMigrado();
    this.dpaqueteMigrado.controlSubsidio =  paqueteHabilitado.controlSubsidio;
    const datoMigracion = ({idmadre: paqueteHabilitado.controlSubsidio.subsidio.embarazo.beneficiarioCondicion.beneficiario.idpersona, fum: paqueteHabilitado.controlSubsidio.subsidio.embarazo.fechaUltimaMenstruacion, idsub: paqueteHabilitado.controlSubsidio.subsidio.idSubsidio, 
      nropaquete: paqueteHabilitado.numeroPaquete, idestablecimientosalud:this.paqueteHabilitadoDTO.idCentroSalud, idmadresuppv: paqueteHabilitado.controlSubsidio.subsidio.idMadreSuppvMigrado, fechacontrol: paqueteHabilitado.controlSubsidio.fechaControl,
      nroformulario: paqueteHabilitado.controlSubsidio.subsidio.numeroFormularioSuppv, usuarioregistro: paqueteHabilitado.usuarioCreacion, fecharegistro: paqueteHabilitado.fechaCreacion, aro: paqueteHabilitado.controlSubsidio.subsidio.embarazo.aro,
      codigo: this.paqueteHabilitadoDTO.idCentroSalud, tipoarea: paqueteHabilitado.tipoArea.idParametrica, id_paquetes_habilitados: paqueteHabilitado.idPaqueteHabilitado, id_control_subsidio: paqueteHabilitado.controlSubsidio.idControlSubsidio});
    this.dpaqueteMigrado.datosMigracion = JSON.stringify(datoMigracion);
    this.paqueteHabilitadoDTO.idPersona= this.beneficiario.idpersona;

    this.paqueteMigradoService.createPaqueteMigrado(this.dpaqueteMigrado).subscribe((response)=>{
      this.router.navigate(
        [`/gestionFormularioSubsidio/personaAutorizada/${this.idpersona}/${this.idSubsidio}`]      
      );
    });
  }
  
  getTipoAreaActivos() {
    this.tipoAreaService.getAllTipoAreaActivos().subscribe((response) => {
      this.tipoAreas = response;  
    });    
  } 

  buscaCentroSalud(e){
    if(e.length>2){
      this.isLoading = true;
      this.searchChange$.next(e); 
      this.centroSaludService.searchByDescripcion(e).subscribe((response) => {
        this.establecimientosExternos = response;
        this.isLoading = false;
      });
    }
  }

}
