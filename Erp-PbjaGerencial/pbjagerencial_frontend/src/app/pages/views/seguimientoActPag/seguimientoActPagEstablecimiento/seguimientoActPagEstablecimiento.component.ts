import { HttpEventType } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { NgbCalendar, NgbDatepickerI18n, NgbDateStruct, NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { danio, ddia, dfechafin, dfechainicio, dmes, formatdatepicker,verificadorFiltroReporte } from '../../../../config/constantes';
import { CentroSalud } from '../../../../entities/centroSalud';
import { Departamento } from '../../../../entities/departamento';
import { ParametrosReporte } from '../../../../entities/parametrosReporte';
import { RedSalud } from '../../../../entities/redSalud';
import { LoginService } from '../../login/login.service';
import { CentroSaludService } from '../../services/centroSalud/centroSalud.service';
import { CustomDatepickerI18nService, I18n } from '../../services/datepicker-i18n.module';
import { DepartamentoService } from '../../services/departamento/departamento.service';
import { RedSaludService } from '../../services/redSalud/redSalud.service';
import { SeguimientoActPagService } from '../seguimientoActPag.service';
@Component({
  selector: 'app-seguimientoActPagEstablecimiento',
  templateUrl: './seguimientoActPagEstablecimiento.component.html',
  providers: [I18n,{provide: NgbDatepickerI18n, useClass: CustomDatepickerI18nService}]
})
export class SeguimientoActPagEstablecimientoComponent implements OnInit {

  tituloPanel :String = "Seguimiento de Activacion y Pagos por Establecimiento";
  titulo: String;
  modalOptions:NgbModalOptions;
  fechainicio: NgbDateStruct;
  fechafin: NgbDateStruct;
  reporteURL: string;
  nombreReporte: string = 'SeguimientoActivacionPagoEstablecimiento';
  formatdatepicker = formatdatepicker;

  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = false;
  carga: boolean = false;

  ddepartamentos: Departamento[];
  dredSaluds: RedSalud[];
  dcentroSaluds: CentroSalud[];
  ddepartamento: Departamento;
  dredSalud: RedSalud;
  dcentroSalud: CentroSalud;

  progreso: number = 0;
  
  constructor(private seguimientoActPagService: SeguimientoActPagService, private loginService : LoginService, private departamentoService: DepartamentoService,
    private redSaludService: RedSaludService, private centroSaludService: CentroSaludService, private calendar: NgbCalendar,
    private ngModal:NgbModal) {
      this.modalOptions = {
        backdrop: 'static',
        size:'xl',
        backdropClass: 'customBackdrop',      
        keyboard: false
      };

      this.fechainicio = { year: danio, month: 1, day: 1 };
      this.fechafin = { year: danio, month: dmes, day: ddia };
    }

  ngOnInit() {   
    this.dparametrosReporte.fechaInicio =  dfechainicio;
    this.dparametrosReporte.fechaFin = dfechafin;
    this.getAllDepartamentos();
  }

  getAllDepartamentos() {
    this.departamentoService.getAllDepartamentos()
    .subscribe((response) => {
      this.ddepartamentos = response;
    });
  }

  getAllRedSaluds(departamento) {
    this.dparametrosReporte.redSalud = "undefined";
    this.dparametrosReporte.centroSalud = "undefined";

    if(departamento === undefined || departamento === "undefined"){
      this.dredSaluds = [];
      this.dcentroSaluds = [];
    }else{
      this.redSaludService.getAllRedSaluds(departamento.id)
      .subscribe((response) => {
        this.dredSaluds = response;
      });
    }
  }

  getAllCentroSaluds(redSalud) {
    this.dparametrosReporte.centroSalud = "undefined";
    if(redSalud === undefined || redSalud === "undefined"){
      this.dcentroSaluds = [];
    }else{
      this.centroSaludService.getAllCentroSaludsRedSalud(redSalud.id)
      .subscribe((response) => {
        this.dcentroSaluds = response;
      });
    }
  }

  getCargarReporte(tipo:string){
    this.dparametrosReporte.tipo = tipo;
    this.dparametrosReporte.usuario = this.loginService.usuario.usuario;
    this.dparametrosReporte = verificadorFiltroReporte(this.dparametrosReporte);
    this.carga = true;
    if(tipo === 'pdf'){
      this.deletehijo();
    }
    this.getSeguimientoActPagEstablecimiento();
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getSeguimientoActPagEstablecimiento(){
    this.seguimientoActPagService.getSeguimientoActPagEstablecimiento(this.dparametrosReporte).subscribe( data=> {
      const file = new Blob([data], { type: 'application/'+this.dparametrosReporte.tipo });
      this.reporteURL = window.URL.createObjectURL(file);
      this.carga = false;
      this.visualizarReporte();
    })
  }

  getCargarReporteExcel(tipo:string){
    this.dparametrosReporte.tipo = tipo;
    this.dparametrosReporte = verificadorFiltroReporte(this.dparametrosReporte);
    this.carga = true;
    //this.deletehijo();
    this.getSeguimientoActPagEstablecimientoExcel();
  }

  getSeguimientoActPagEstablecimientoExcel(){
    this.seguimientoActPagService.getSeguimientoActPagEstablecimientoExcel(this.dparametrosReporte).subscribe( data=> {
      const file = new Blob([data], { type: 'application/'+this.dparametrosReporte.tipo });
      this.reporteURL = window.URL.createObjectURL(file);
      this.carga = false;
      this.visualizarReporte();
    })
  }

  visualizarReporte(){
    if(this.dparametrosReporte.tipo == 'pdf'){

      const reporte = document.createElement("embed");
      reporte.setAttribute("style", "display:block;");
      reporte.src = this.reporteURL;
      reporte.type = "application/pdf"
      reporte.width = "100%"
      reporte.height = "600px"
      document.getElementById("pdfvizualizador").appendChild(reporte);
    }

    if(this.dparametrosReporte.tipo== 'xlsx'){
      const reporte = document.createElement("a");
      reporte.setAttribute("style", "display:none;");
      document.body.appendChild(reporte);
      reporte.href = this.reporteURL;
      reporte.download = this.nombreReporte+"."+this.dparametrosReporte.tipo;
      reporte.click();
    }

  }  


}