import { Component, OnInit } from '@angular/core';
import { NgbDateStruct, NgbModal, NgbModalOptions, NgbCalendar, NgbDate, NgbDatepickerI18n } from '@ng-bootstrap/ng-bootstrap';
import { danio, ddia, dfechafin, dfechainicio, dmes, formatdatepicker,meses,verificadorFiltroReporte } from '../../../../config/constantes';
import { ParametrosReporte } from '../../../../entities/parametrosReporte';
import { LoginService } from '../../login/login.service';
import { CustomDatepickerI18nService, I18n } from '../../services/datepicker-i18n.module';
import { SuppvService } from '../suppv.service';
import { Departamento } from '../../../../entities/sibja/departamento';
import { RedSalud } from '../../../../entities/sibja/red-salud';
import { CentroSalud } from '../../../../entities/sibja/centroSalud';
import { Usuario } from '../../../../entities/usuario';
import { DepartamentoService } from '../../services/departamento/departamento.service';
import { MunicipioService } from '../../services/municipio/municipio.service';
import { RedSaludService } from '../../services/redSalud/redSalud.service';
import { CentroSaludService } from '../../services/centroSalud/centroSalud.service';
import { GestionSuppv } from '../../../../entities/sibja/gestionSuppv';

@Component({
  selector: 'app-seguimientoPaquetesHabilitadosEntregados',
  templateUrl: './seguimientoPaquetesHabilitadosEntregados.component.html',
  providers: [I18n,{provide: NgbDatepickerI18n, useClass: CustomDatepickerI18nService}],
  styles: [`nz-select {
    width: 50%;
  }`]
})
export class SeguimientoPaquetesHabilitadosEntregadosComponent implements OnInit {
  tituloPanel :String = "Seguimiento Paquetes Habilitados SUPPV";
  titulo: String;
  modalOptions:NgbModalOptions;
  fechainicio: NgbDateStruct;
  fechafin: NgbDateStruct;
  reporteURL: string;
  nombreReporte: string = 'SeguimientoPaquetesHabilitadosSuppv';
  formatdatepicker = formatdatepicker;

  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = false;
  carga: boolean = false;

  /*Usuario*/
  dusuario: Usuario = new Usuario();

  dgestions: GestionSuppv[];
  dmeses = [];

  ddepartamentos: Departamento[];
  dredSaluds: RedSalud[];
  dcentroSaluds: CentroSalud[];
  ddepartamento: Departamento;
  dredSalud: RedSalud;
  dcentroSalud: CentroSalud;


  
  constructor(private suppvService: SuppvService, private loginService : LoginService, private departamentoService : DepartamentoService, private municipioService : MunicipioService,
    private redSaludService : RedSaludService, private centroSaludService : CentroSaludService, private calendar: NgbCalendar, private ngModal:NgbModal) {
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
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
    this.getDepartamentosUsuario(this.dusuario);
    this.dmeses = JSON.parse(meses);
  }

  getDepartamentosUsuario(dusuario) { 
    this.departamentoService.getAllDepartamentosUsuario(dusuario.idusuario)
    .subscribe((response) => {
      this.ddepartamentos = response.departamentos;
    });
  }

  getAllRedSaluds(departamento) {
    this.dparametrosReporte.redSalud = "undefined";
    this.dparametrosReporte.centroSalud = "undefined";

    if(departamento === undefined || departamento === "undefined"){
      this.dredSaluds = [];
      this.dcentroSaluds = [];
    }else{
      this.redSaludService.getAllHealthRedAssignedDepartamento(departamento)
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
      this.centroSaludService.getAllHealthCenterAssignedRedHealth(redSalud)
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
    this.getSeguimientoPaquetesHabilitadosSuppv();
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getSeguimientoPaquetesHabilitadosSuppv(){
    this.suppvService.getSeguimientoPaquetesHabilitadosSuppv(this.dparametrosReporte).subscribe( data=> {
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
    this.getSeguimientoPaquetesHabilitadosSuppvExcel();
  }

  getSeguimientoPaquetesHabilitadosSuppvExcel(){
    this.suppvService.getSeguimientoPaquetesHabilitadosSuppvExcel(this.dparametrosReporte).subscribe( data=> {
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
