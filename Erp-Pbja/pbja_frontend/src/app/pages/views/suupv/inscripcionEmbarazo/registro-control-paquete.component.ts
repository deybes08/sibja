import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';
import Swal from 'sweetalert2';
import { CentroSaludService } from '../../services/centro-salud/centro-salud.service';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { ReporteBeneficiariaService } from '../reporte/reporte-beneficiaria.service';
import { EmbarazoService } from '../../services/embarazo/embarazo.service';
import { Embarazo } from '../../../../entities/bja/embarazo';
import { TipoEmbarazo } from '../../../../entities/suppv/tipoEmbarazo';
import { TipoEmbarazoService } from '../tipo-embarazo/tipo-embarazo.service';
import { SubsidioService } from '../../services/subsidio/subsidio.service';
import { Subsidio } from '../../../../entities/suppv/subsidio';
import { PaqueteHabilitadoDTO } from '../../../../entities/suppv/paqueteHabilitadoDTO';
import { PaqueteHabilitadoService } from '../../services/paquete-habilitado/paquete-habilitado.service';
import { ControlSubsidio } from '../../../../entities/suppv/controlSubsidio';
import { CronograGestacionalService } from '../../services/cronograma-gestacional/cronograma-gestacional.service';
import { TipoAreaService } from '../tipo-area/tipo-area.service';
import { TipoArea } from '../../../../entities/suppv/tipoArea';

@Component({
  selector: 'app-registro-control-paquete',
  templateUrl: './registro-control-paquete.component.html',
  styleUrls: ['./registro-control-paquete.component.css']
})
export class RegistroControlPaqueteComponent implements OnInit {

  tituloPanel: string = "Registro de Control y Paquete";
  url: string = "/personaAutorizada";
  urlVolver: any='/inscripcionEmbarazo'; 
  embarazo: Embarazo=new Embarazo();
  paqueteHabilitadoDTO:PaqueteHabilitadoDTO =new PaqueteHabilitadoDTO();
  establecimientos: any = [];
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

  constructor(
    private ngModal: NgbModal,
    private route: ActivatedRoute,
    private router: Router,
    private beneficiarioService: BeneficiarioService,
    private centroSaludService: CentroSaludService,
    private reporteBeneficiaria: ReporteBeneficiariaService,
    private embarazoService: EmbarazoService,
    private tipoEmbarazoService: TipoEmbarazoService,
    private subsidioService: SubsidioService,
    private paqueteHabilitadoService: PaqueteHabilitadoService,
    private cronogramaService: CronograGestacionalService,
    private tipoAreaService: TipoAreaService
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
    this.getTipoEmbarazos();
    this.obtenerEmbarazo();
    this.listarEstablecimientos();
    this.getBeneficiario();
    this.getSubsidio();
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
    });    
  }

  obtenerRangoPaquete(){
    this.cronogramaService.getRangoPaquete(this.idSubsidio).subscribe((response) => {
      this.rangoPaquete = response[0];
      //console.log(this.rangoPaquete);
    });    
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

  confirmarAnulacion(){
    this.subsidioService.anularSubsidio(this.subsidio).subscribe((response) => {
      this.close();
      this.router.navigate(
        [`/beneficiario`]      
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

  compararTipoEmbarazo(o1: TipoEmbarazo, o2: TipoEmbarazo): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  getTipoEmbarazos() {
    this.tipoEmbarazoService.getAllTipoEmbarazo().subscribe((response) => {
      this.tiposEmbarazos = response;  
    });    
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

  registrarPaquete(){
    this.paqueteHabilitadoDTO.idControlSubsidio= this.idControlSubsidio;
    this.paqueteHabilitadoDTO.idPersona= this.idpersona;
    this.paqueteHabilitadoDTO.idSubsidio = this.idSubsidio;
    this.paqueteHabilitadoService.createPaqueteHabilitado(this.paqueteHabilitadoDTO).subscribe((response) => {
      this.router.navigate(
        [`/personaAutorizada/${this.idpersona}/${this.idSubsidio}`]      
      );
    });
  }

  getTipoAreaActivos() {
    this.tipoAreaService.getAllTipoAreaActivos().subscribe((response) => {
      this.tipoAreas = response;  
    });    
  } 
}
