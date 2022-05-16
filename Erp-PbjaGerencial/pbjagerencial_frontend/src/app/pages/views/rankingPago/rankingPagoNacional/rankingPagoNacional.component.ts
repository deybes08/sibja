import { Component, OnInit } from '@angular/core';
import { NgbDateStruct, NgbModal, NgbModalOptions, NgbCalendar, NgbDate, NgbDatepickerI18n } from '@ng-bootstrap/ng-bootstrap';
import { formatdatepicker, gestiones, meses, verificadorFiltroReporte } from '../../../../config/constantes';
import { ParametrosReporte } from '../../../../entities/parametrosReporte';
import { LoginService } from '../../login/login.service';
import { CustomDatepickerI18nService, I18n } from '../../services/datepicker-i18n.module';
import { RankingPagoService } from '../rankingPago.service';

@Component({
  selector: 'app-menoresInscritos',
  templateUrl: './rankingPagoNacional.component.html',
  providers: [I18n,{provide: NgbDatepickerI18n, useClass: CustomDatepickerI18nService}]
})
export class RankingPagoNacionalComponent implements OnInit {

  tituloPanel :String = "Ranking Pago Nacional";
  titulo: String;
  modalOptions:NgbModalOptions;
  fechainicio: NgbDateStruct;
  fechafin: NgbDateStruct;
  reporteURL: string;
  nombreReporte: string = 'RankingPagoNacional';
  formatdatepicker = formatdatepicker;

  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = true;
  carga: boolean = false;
  
  constructor(private rankingPagoService: RankingPagoService, private loginService : LoginService,
     private calendar: NgbCalendar, private ngModal:NgbModal) {
      this.modalOptions = {
        backdrop: 'static',
        size:'xl',
        backdropClass: 'customBackdrop',      
        keyboard: false
      };

      this.fechainicio = { year: new Date().getFullYear(), month: 1, day: 1 };
      this.fechafin = this.calendar.getToday(); 
    }

  ngOnInit() {  
    this.dparametrosReporte.fechaInicio =  (new Date(new Date().getFullYear(), 0, 1).toISOString().split('T')[0]).toString();
    this.dparametrosReporte.fechaFin = formatdatepicker(this.calendar.getToday())
  }

  getCargarReporte(tipo:string){
    this.dparametrosReporte.tipo = tipo;
    this.dparametrosReporte.usuario = this.loginService.usuario.usuario;
    this.dparametrosReporte = verificadorFiltroReporte(this.dparametrosReporte);
    this.carga = true;
    this.deletehijo();
    this.getRankingPagoNacional();
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getRankingPagoNacional(){
    this.rankingPagoService.getRankingPagoNacional(this.dparametrosReporte).subscribe( data=> {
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
    this.deletehijo();
    this.getRankingPagoNacionalExcel();
  }

  getRankingPagoNacionalExcel(){
    this.rankingPagoService.getRankingPagoNacionalExcel(this.dparametrosReporte).subscribe( data=> {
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

