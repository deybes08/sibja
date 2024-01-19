import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { Beneficiario } from '../../../../entities/bja/beneficiario';
import { Genero } from '../../../../entities/genero';
import { Pais } from '../../../../entities/pais';
import { TipoDocumento } from '../../../../entities/tipodocumento';
import { GeneroService } from '../../services/genero/genero.service';
import { PaisService } from '../../services/pais/pais.service';
import { PersonaService } from '../../services/persona/persona.service';
import { TipoDocumentoService } from '../../services/tipo-documento/tipo-documento.service';
import { BeneficiarioService } from '../beneficiario/beneficiario.service';
import { ReporteBeneficiariaService } from '../reporte/reporte-beneficiaria.service';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';
import Swal from 'sweetalert2';
import { AsignacionTitularSuppvDTO } from '../../../../entities/suppv/asignacionTitularSuppvDTO';
import { AsignacionTitularSuppvService } from '../../services/asignacion-titular-suppv/asignacion-titular-suppv.service';
import { Subsidio } from '../../../../entities/suppv/subsidio';

@Component({
  selector: 'app-cambiar-titular',
  templateUrl: './cambiar-titular.component.html',
  styleUrls: ['./cambiar-titular.component.css'],
  styles: [
    `nz-select {
      width: 100%;
    }`
  ]
})
export class CambiarTitularComponent implements OnInit {

  tituloPanel: string = "Cambiar Persona Autorizada";
  urlVolver: any='/detalleSubsidio'; 
  pregunta : boolean=true;
  total: number=0;
  buscarBeneficiario :any={};
  cargando:boolean=false;
  beneficiarios: Beneficiario[];
  beneficiario:any;
  nuevaPersona:any={};
  modalOptions: NgbModalOptions;
  modalOptionsMd: NgbModalOptions;
  tituloModal:string;
  idpersona:number=Number(this.route.snapshot.paramMap.get("idpersona"));
  idSubsidio:number=Number(this.route.snapshot.paramMap.get("idSubsidio"));
  personasAutorizadas: any = [];
  personaAutorizadaElegida: any = {};
  buscadorActivo:boolean=false;
  tipoDocumentos: TipoDocumento[];
  generos: Genero[];
  paises: Pais[];
  pais: Pais;
  verElementosComplemento: Boolean = false;
  verElementosExpedido: Boolean = false;
  verTablaBeneficiarios: Boolean = false;
  verElementosExtranjero: Boolean = false;
  cargandoReporte:boolean=false;
  reporteUrl: string;
  modalOptionsPdf: NgbModalOptions;
  asignacionTitularSuppvDTO: AsignacionTitularSuppvDTO=new AsignacionTitularSuppvDTO(); 
  subsidio:Subsidio =new Subsidio();
  anteriores:any=[];

  constructor(
    private ngModal: NgbModal,
    private route: ActivatedRoute,
    private router: Router,
    private beneficiarioService: BeneficiarioService,
    private personaService: PersonaService,
    private tipoDocumentoService: TipoDocumentoService,
    private generoService: GeneroService,
    private paisService: PaisService,
    private reporteBeneficiaria: ReporteBeneficiariaService,
    private asignacionTitularSuppvService: AsignacionTitularSuppvService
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
    this.getBeneficiario();
    this.getAllTipoDocumentos();
    this.getAllGenero();
    this.getAllPais();
  }

  getBeneficiario() {
    this.beneficiarioService.getBeneficiarioId(this.idpersona).subscribe((response) => {
      this.beneficiario = response.beneficiario;  
      this.beneficiario.menorDeEdadMensaje = response.menorDeEdadMensaje;
      this.beneficiario.edadPersona = response.edadPersona;
    });
  }   

  buscarPersonaAutorizada() {
    this.buscadorActivo= true;
    this.cargando= true;
    this.personasAutorizadas= [];   
    if (this.buscarBeneficiario.nroDocumento != "" && this.buscarBeneficiario.fechaNacimiento != undefined) {
      this.personaService.buscarPersonaAutorizada(this.buscarBeneficiario).subscribe((response) => {
        this.personasAutorizadas= response.persona;
        this.cargando=false;
      });
    }    
  } 
  
  close() {
    this.ngModal.dismissAll();
  }

  getAllTipoDocumentos() {
    this.tipoDocumentoService.getAllTipoDocumentos().subscribe((response) => {
      this.tipoDocumentos = response.filter(persona => persona.tipoDocumento != 'PASAPORTE');
    });
  }

  getAllGenero() {
    this.generoService.getAllGenero().subscribe((response) => {
      this.generos = response;
    });
  }

  getAllPais() {
    this.paisService.getAllPais()
    .subscribe((response) => {
      this.paises = response;
    });
  }

  validarCamposTipoDocumento(tipoDocumento) {
    let pais: Pais = {
      idPais: 23,
      descripcionPais: "BOLIVIA",
      estado: true
    };

    if(tipoDocumento.idTipoDocumento == 3){
      this.verElementosExtranjero=true;      
      this.nuevaPersona.pais = null;
      this.pais = null;
    }else{
      this.verElementosExtranjero=false;
      this.nuevaPersona.pais = pais;
      this.pais = pais;
    }
    if(tipoDocumento.idTipoDocumento == 1) {
      this.verElementosComplemento = true;
      this.verElementosExpedido = true;
    } else if(tipoDocumento.idTipoDocumento == 5 || tipoDocumento.idTipoDocumento == 4){
      this.verElementosComplemento = true;
      this.verElementosExpedido = false;
      this.nuevaPersona.extension = '';
    }else {
      this.verElementosComplemento = false;
      this.verElementosExpedido = false;
      this.nuevaPersona.complemento = '';
      this.nuevaPersona.extension = '';
    }
  }

  confirmarPersonaModal(item, confirmarPersonaAutorizada){
    this.personaAutorizadaElegida = item;
    this.tituloModal = "Confirmar Persona Autorizada";    
    this.ngModal.open(confirmarPersonaAutorizada, this.modalOptionsMd);  
  }

  nuevoRegistroPersonaAutorizada(nuevePersonaAutorizada){    
    this.tituloModal = "Nueva Persona Autorizada";    
    this.ngModal.open(nuevePersonaAutorizada, this.modalOptions);    
  }

  registrarPersonaAutorizada(){
    console.log(this.nuevaPersona);
    this.asignacionTitularSuppvService.createPersonaAutorizada(this.nuevaPersona, this.idSubsidio).subscribe((response) => {  
      this.close();
      this.router.navigate(
        [`/detalleSubsidio/${this.idpersona}/${this.idSubsidio}`]      
      );
      Swal.fire('Correcto', 'Se cambió a la persona autorizada', 'success');
    });          
  }

  confirmarPersona(idPersona){    
    this.asignacionTitularSuppvDTO.idPersona = idPersona;
    this.asignacionTitularSuppvDTO.idSubsidio = this.idSubsidio;
    this.asignacionTitularSuppvService.createAsignacionTitularSuppv(this.asignacionTitularSuppvDTO).subscribe((response) => {    
      this.close();
      this.router.navigate(
        [`/detalleSubsidio/${this.idpersona}/${this.idSubsidio}`]      
      );
      Swal.fire('Correcto', 'Se cambió a la persona autorizada', 'success');
    });
  }

  titularesAnteriores(historial){
    this.asignacionTitularSuppvService.listarAnterioresTitulares(this.idSubsidio).subscribe((response) => { 
      this.anteriores = response;  
      this.ngModal.open(historial, this.modalOptionsMd);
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

}
