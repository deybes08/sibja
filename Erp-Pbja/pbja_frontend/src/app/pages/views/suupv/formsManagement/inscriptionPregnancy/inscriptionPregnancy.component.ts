import { Component, OnInit } from '@angular/core';
import { ActivatedRoute, Router } from '@angular/router';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { catchError } from 'rxjs/operators';
import { throwError } from 'rxjs';
import Swal from 'sweetalert2';
import { BeneficiarioService } from '../../beneficiario/beneficiario.service';
import { ReporteBeneficiariaService } from '../../reporte/reporte-beneficiaria.service';
import { EmbarazoService } from '../../../services/embarazo/embarazo.service';
import { CorresponsabilidadSuppvService } from '../../../services/corresponsabilidad-suppv/corresponsabilidad-suppv.service';
import { TipoEmbarazoService } from '../../tipo-embarazo/tipo-embarazo.service';
import { TipoEmbarazo } from '../../../../../entities/bja/tipoEmbarazo';
import { EmbarazoDTO } from '../../../../../entities/bja/embarazoDTO';
import { CronograGestacionalService } from '../../../services/cronograma-gestacional/cronograma-gestacional.service';
import { NgForm } from '@angular/forms';

@Component({
  selector: 'app-inscriptionPregnancy',
  templateUrl: './inscriptionPregnancy.component.html'
})
export class InscriptionPregnancyComponent implements OnInit {

  tituloPanel: string = "Habilitación Embarazo";
  urlVolver: any = '/administradorSuppv';
  embarazo: EmbarazoDTO = new EmbarazoDTO();
  verCronograma: boolean = false;
  verFormulario: boolean = false;
  beneficiario: any;
  modalOptions: NgbModalOptions;
  tituloModal: string = 'Datos Beneficiaria';
  embarazos: any = [];
  cronograma: any = [];
  idpersona: number = Number(this.route.snapshot.paramMap.get("idpersona"));
  cargandoReporte: boolean = false;
  reporteUrl: string;
  modalOptionsPdf: NgbModalOptions;
  cargando: boolean = false;
  fechaControl: string;
  tiposEmbarazos: TipoEmbarazo[] = [];
  formHabilitacionActivo=true;
  tituloReporte: string = 'DATOS DE LA BENEFICIARIA';
  nroPaq: number = 0;

  formularioEnviado = false;

  constructor(
    private ngModal: NgbModal,
    private route: ActivatedRoute,
    private router: Router,
    private beneficiarioService: BeneficiarioService,
    private reporteBeneficiaria: ReporteBeneficiariaService,
    private corresponsabilidadSuppv: CorresponsabilidadSuppvService,
    private tipoEmbarazoService: TipoEmbarazoService,
    private cronogramaGestacionalService: CronograGestacionalService,    
    private embarazoService: EmbarazoService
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
    this.getTipoEmbarazos();
    this.getBeneficiario();    
    this.fechaControl = this.formatoFecha('yyyy-mm-dd');
  }

  getBeneficiario() {
    this.beneficiarioService.getBeneficiarioId(this.idpersona).subscribe((response) => {
      this.beneficiario = response.beneficiario;
      this.beneficiario.menorDeEdadMensaje = response.menorDeEdadMensaje;
      this.beneficiario.edadPersona = response.edadPersona;
      this.listarEmbarazos(this.beneficiario.idBeneficiarioMigrado);
    });
  }

  getTipoEmbarazos() {
    this.tipoEmbarazoService.getAllTipoEmbarazo().subscribe((response) => {
      this.tiposEmbarazos = response;
    });
  }

  verificaTalla() {
    if (this.embarazo.talla > 200 || this.embarazo.talla < 101) {
      return false;
    }
    return true;
  }

  verificaFechas() {
    let fum = new Date(this.embarazo.fechaUltimaMenstruacion);
    let fup = new Date(this.embarazo.fechaUltimoParto);
    if (fum.getTime() <= fup.getTime()) {
      return false;
    }
    return true;
  }

  listarEmbarazos(id) {
    this.cargando = true;
    this.corresponsabilidadSuppv.buscarCorresponsabilidadesMadre(id).subscribe((response) => {
      if(response.codigo==0){
        this.verFormulario = false;
      }else{
        this.embarazos = response.corresponsabilidades;
      }
      this.cargando = false;
    });
  }

  generarCronograma() {    
    this.cronograma = [];
    this.cronogramaGestacionalService.getCronograma(this.fechaControl, this.embarazo.fechaUltimaMenstruacion).subscribe((response) => {
      if(response.codigo==1){
        this.cronograma = response.cronogramaGestacional;
        this.embarazo.idTipoEdadGestacional=response.tipoEdadGestacional;
        this.verCronograma = true;
        this.formHabilitacionActivo=false;
      }else{
        Swal.fire('Alerta!', response.mensaje, 'warning');
      }      
    });    
  }

  agregarCrononogramaPaqueteWARA(){
    this.cronograma = [];

    this.cronogramaGestacionalService.getCronogramaxTipo(this.fechaControl, this.embarazo.fechaUltimaMenstruacion, 'SEMANAL').subscribe((response) => {
      if(response.codigo==1){
        for (let p = 0; p < response.cronogramaGestacional.length; p++) {
          if(Number(this.nroPaq) === response.cronogramaGestacional[p].nroPaquete){
            response.cronogramaGestacional[p].fechaControl = this.fechaControl;
          }else{
            response.cronogramaGestacional[p].fechaControl = null;
          }
        }
        this.cronograma = response.cronogramaGestacional; 
        this.embarazo.idTipoEdadGestacional=response.tipoEdadGestacional;
        this.verCronograma = true;
        this.formHabilitacionActivo=false;
      }else{
        Swal.fire('Alerta!', response.mensaje, 'warning');
      }

    });
  }

  elegirEmbarazo(item) {
    this.embarazo = item;
    this.embarazo.idCorresponsabilidad = item.id;
    if(item.aro==0 || !item.aro){
      this.embarazo.aro=false;
    }else{
      this.embarazo.aro=true;
    }
    if(item.embarazo=='Único'){
      this.embarazo.tipoEmbarazo= {
        "idParametrica": 17,
        "abreviatura": "U",
        "descripcion": "ÚNICO",
        "estado": true,
        "estadoRegistro": true,
        "usuarioCreacion": null,
        "fechaCreacion": null,
        "hostCreacion": null,
        "usuarioModificacion": null,
        "fechaModificacion": null,
        "hostModificacion": null
      }
    }else{
      this.embarazo.tipoEmbarazo = {
        "idParametrica": 18,
        "abreviatura": "M",
        "descripcion": "MULTIPLE",
        "estado": true,
        "estadoRegistro": true,
        "usuarioCreacion": null,
        "fechaCreacion": null,
        "hostCreacion": null,
        "usuarioModificacion": null,
        "fechaModificacion": null,
        "hostModificacion": null
      }      
    }
    this.verFormulario = true;
  }

  compararEmbarazo(o1: TipoEmbarazo, o2: TipoEmbarazo): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idParametrica === o2.idParametrica;
  }

  cancelarEmbarazoElegido() {
    this.verCronograma = false;
    this.formHabilitacionActivo=true;
  }

  verificarFechaControl() {
    if (!this.verificaTalla()) {
      Swal.fire('Atención', 'La talla es incorrecta', 'warning');      
    } else {      
      if(!this.verificaFechas()){
        Swal.fire('Atención', 'La fecha de último parto no puede ser mayor a la fecha de última menstruación', 'warning');
      }else{
        //this.generarCronograma();  
        this.agregarCrononogramaPaqueteWARA();
      }
    }
  }

  close() {
    this.ngModal.dismissAll();
  }

  registrarEmbarazo(form: NgForm) {
    this.embarazo.fechaControl = this.fechaControl;
    this.embarazo.idPersona = this.idpersona;

    if (!this.formularioEnviado) {
        this.embarazoService.createEmbarazo(this.embarazo).subscribe((response) => {
          for (let i = 0; i < this.cronograma.length; i++) {
            const fila = this.cronograma[i];
            if(fila.nroPaquete!=null){
              this.cronogramaGestacionalService.createCronograma(fila, response.subsidio.idSubsidio).subscribe((response) => {
              });        
            } 
            if(i==(this.cronograma.length-1)){
              this.router.navigate(
                [`/gestionFormularioSubsidio/registroControlPaquete/${this.idpersona}/${response.subsidio.idSubsidio}/${response.controlSubsidio.idControlSubsidio}`]
              );  
            }
          }
        });
      this.formularioEnviado = true;
    }
    
  }

  formatoFecha(formato) {   
    const hoy = new Date();   
    const map = {
      dd: hoy.getDate().toString().padStart(2, "0"),
      mm: (hoy.getMonth() + 1).toString().padStart(2, "0"),
      yyyy: hoy.getFullYear()
    }
    return formato.replace(/dd|mm|yyyy/gi, matched => map[matched])
  } 

  //////////////ver datos beneficiaria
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
      const file = new Blob([data], { type: 'application/pdf' });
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
