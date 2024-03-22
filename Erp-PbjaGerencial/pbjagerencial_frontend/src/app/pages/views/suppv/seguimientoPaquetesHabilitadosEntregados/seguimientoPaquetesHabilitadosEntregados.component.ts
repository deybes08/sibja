import { SuppvDTOService } from './../../services/suppv/suppvDTO.service';
import { Component, OnInit } from '@angular/core';
import { NgbDateStruct, NgbModal, NgbModalOptions, NgbCalendar, NgbDate, NgbDatepickerI18n } from '@ng-bootstrap/ng-bootstrap';
import { danio, ddia, dfechafin, dfechainicio, dmes, formatdatepicker,meses,verificadorFiltroReporte } from '../../../../config/constantes';
import { ParametrosReporte } from '../../../../entities/parametrosReporte';
import { LoginService } from '../../login/login.service';
import { CustomDatepickerI18nService, I18n } from '../../services/datepicker-i18n.module';
import { IDropdownSettings } from 'ng-multiselect-dropdown';
import { SuppvService } from '../suppv.service';
import { Departamento } from '../../../../entities/sibja/departamento';
import { RedSalud } from '../../../../entities/sibja/red-salud';
import { CentroSalud } from '../../../../entities/sibja/centroSalud';
import { Usuario } from '../../../../entities/usuario';
import { DepartamentoService } from '../../services/departamento/departamento.service';
import { MunicipioService } from '../../services/municipio/municipio.service';
import { RedSaludService } from '../../services/redSalud/redSalud.service';
import { CentroSaludService } from '../../services/centroSalud/centroSalud.service';
import { Municipio } from '../../../../entities/sibja/municipio';
import { GestionSuppvDTO } from '../../../../entities/sibja/gestionSuppv';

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
  nombreReporte: string = 'SeguimientoPaquetesHabilitadosEntregadosSuppv';
  formatdatepicker = formatdatepicker;
  dropdownSettings:IDropdownSettings = {};
  dropdownSettingsYear:IDropdownSettings = {};
  dropdownSettingsMonth:IDropdownSettings = {};
  dropdownSettingsDepartment:IDropdownSettings = {};
  dropdownSettingsMunicipality:IDropdownSettings = {};
  dropdownSettingsHealthNetwork:IDropdownSettings = {};
  dropdownSettingsHealthCenter:IDropdownSettings = {};

  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = false;
  carga: boolean = false;

  /*Usuario*/
  dusuario: Usuario = new Usuario();

  dyears: GestionSuppvDTO[];
  dmonths = [];

  ddepartments: Departamento[];
  dmunicipalitys: Municipio[];
  dhealthNetworks: RedSalud[];
  dhealthCenters: CentroSalud[];
  
  constructor(private suppvService: SuppvService, private loginService : LoginService, private suppvDTOService : SuppvDTOService, private departamentoService : DepartamentoService,
  private municipioService : MunicipioService, private redSaludService : RedSaludService, private centroSaludService : CentroSaludService, private calendar: NgbCalendar, private ngModal:NgbModal) {
      this.modalOptions = {
        backdrop: 'static',
        size:'xl',
        backdropClass: 'customBackdrop',      
        keyboard: false
      };

      this.fechainicio = { year: danio, month: 1, day: 1 };
      this.fechafin = { year: danio, month: dmes, day: ddia };

      this.dropdownSettings = {
        singleSelection: false,
        selectAllText: 'Seleccionar Todo',
        unSelectAllText: 'DesSeleccionar Todo',
        searchPlaceholderText: 'Buscar',
        itemsShowLimit: 3,
        allowSearchFilter: true
      };
    }

  ngOnInit() {  
    this.dparametrosReporte.fechaInicio =  dfechainicio;
    this.dparametrosReporte.fechaFin = dfechafin;
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
    this.getAllYearsSuppv();
    this.getDepartamentosUsuario(this.dusuario);
  }

  getAllYearsSuppv() { 
    this.dropdownSettingsYear = {...this.dropdownSettings, idField:'gestion', textField:'gestion'};    
    this.suppvDTOService.getAllYearsSuppv().subscribe((response) => {
      this.dyears = response;
      this.dropdownSettingsMonth = {...this.dropdownSettings, idField:'id', textField:'desc'};  
      this.dmonths = JSON.parse(meses);
    });
  }

  getDepartamentosUsuario(dusuario) { 
    this.dropdownSettingsDepartment = {...this.dropdownSettings, idField:'idDepartamento', textField:'descripcion'};    
    this.departamentoService.getAllDepartamentosUsuario(dusuario.idusuario).subscribe((response) => {
      this.ddepartments = response.departamentos;
    });
  }

  onItemSelect(item: any) {
    console.log(item);
    console.log(this.dparametrosReporte.ddepartament);
  }
  onSelectAll(items: any) {
    console.log(items);
    console.log(this.dparametrosReporte.ddepartament);
  }

  getAllMunicipalitys(ddepartament) {
    console.log('departamento',ddepartament)
    this.dparametrosReporte.municipio = "undefined";
    this.dparametrosReporte.redSalud = "undefined";
    let a: string[] = []
    a.push("01")
    a.push("02")
    console.log('a',a)
    if(ddepartament === undefined || ddepartament === "undefined"){
      this.dhealthNetworks = [];
      this.dhealthCenters = [];
    }else{
      this.municipioService.getAllMunicipalityAssignedByCodeDepartamento(a).subscribe((response) => {
        this.dmunicipalitys = response;
      });
    }
  }

  getAllHealthNetworks(dmunicipality) {
    this.dparametrosReporte.redSalud = "undefined";
    this.dparametrosReporte.centroSalud = "undefined";

    if(dmunicipality === undefined || dmunicipality === "undefined"){
      this.dhealthNetworks = [];
      this.dhealthCenters = [];
    }else{
      this.redSaludService.getAllHealthNetworkAssignedByCodeMunicipality(dmunicipality).subscribe((response) => {
        this.dhealthNetworks = response;
      });
    }
  }

  getAllHealthCenters(dhealthNetwork) {
    this.dparametrosReporte.centroSalud = "undefined";
    if(dhealthNetwork === undefined || dhealthNetwork === "undefined"){
      this.dhealthCenters = [];
    }else{
      this.centroSaludService.getAllHealthCenterAssignedByCodeHealthNetwork(dhealthNetwork)
      .subscribe((response) => {
        this.dhealthCenters = response;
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
