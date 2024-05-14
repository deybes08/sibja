import { SuppvDTOService } from './../../services/suppv/suppvDTO.service';
import { Component, OnInit } from '@angular/core';
import { NgbDateStruct, NgbModal, NgbModalOptions, NgbCalendar, NgbDate, NgbDatepickerI18n } from '@ng-bootstrap/ng-bootstrap';
import { danio, ddia, dfechafin, dfechainicio, dmes, formatdatepicker,mesesInt,quitarAcentos,verificadorFiltroReporte, brigade, packageStatus, gestiones, typeReport } from '../../../../config/constantes';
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
    selector: 'app-mujeresGestantesHabilitadas',
    templateUrl: './mujeresGestantesHabilitadas.component.html'
})
export class MujeresGestantesHabilitadasComponent implements OnInit {
    tituloPanel :String = "Mujeres Gestantes Habilitadas SUPPV";
    titulo: String;
    modalOptions:NgbModalOptions;
    fechainicio: NgbDateStruct;
    fechafin: NgbDateStruct;
    reporteURL: string;
    nombreReporte: string = 'MujeresGestantesHablitadasSuppv';
    formatdatepicker = formatdatepicker;
    dropdownSettings:IDropdownSettings = {};
    dropdownSettingsYear:IDropdownSettings = {};
    dropdownSettingsMonth:IDropdownSettings = {};
    dropdownSettingsBrigade:IDropdownSettings = {};
    dropdownSettingsPackageStatus:IDropdownSettings = {};
    dropdownSettingsDepartment:IDropdownSettings = {};
    dropdownSettingsMunicipality:IDropdownSettings = {};
    dropdownSettingsHealthNetwork:IDropdownSettings = {};
    dropdownSettingsHealthSector:IDropdownSettings = {};
    dropdownSettingsHealthLevel:IDropdownSettings = {};
    dropdownSettingsHealthCenter:IDropdownSettings = {};
  
    dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
    mostrar: Boolean = false;
    carga: boolean = false;
  
    /*Usuario*/
    dusuario: Usuario = new Usuario();
  
    dyears: GestionSuppvDTO[];
    dmonths: string[];
    dbrigades: string[];
    packageStatuss: string[];
    dtypeReports: number[];
    ddepartments: Departamento[];
    dmunicipalitys: Municipio[];
    dhealthNetworks: RedSalud[];
    dhealthSectors: string[];
    dhealthLevels: string[];
    dhealthCenters: CentroSalud[];
    
    dyear: GestionSuppvDTO[];
    dmonth: number[];
    dbrigade: string[];
    dpackageStatus: string[];
    dtypeReport: number = 0;
    ddepartment: Departamento[];
    dmunicipality: Municipio[];
    dhealthNetwork: RedSalud[];
    dhealthSector: string[];
    dhealthLevel: string[];
    dhealthCenter: CentroSalud[];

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
          unSelectAllText: 'DeSeleccionar Todo',
          searchPlaceholderText: 'Buscar',
          itemsShowLimit: 3,
          allowSearchFilter: true
        };
  
        this.dropdownSettingsYear = {...this.dropdownSettings, idField:'gestion', textField:'gestion'};  
        this.dropdownSettingsMonth = {...this.dropdownSettings, idField:'id', textField:'desc'};  
        this.dropdownSettingsBrigade = {...this.dropdownSettings, idField:'id', textField:'desc'};  
        this.dropdownSettingsPackageStatus = {...this.dropdownSettings, idField:'id', textField:'desc'};  
        this.dropdownSettingsDepartment = {...this.dropdownSettings, idField:'codigo', textField:'descripcion'};      
        this.dropdownSettingsMunicipality = {...this.dropdownSettings, idField:'codigo', textField:'descripcion'};    
        this.dropdownSettingsHealthNetwork = {...this.dropdownSettings, idField:'codigo', textField:'nombreRedSalud'};  
        this.dropdownSettingsHealthSector = {...this.dropdownSettings, idField:'subsector', textField:'subsector'};  
        this.dropdownSettingsHealthLevel = {...this.dropdownSettings, idField:'nivel', textField:'nivel'};  
        this.dropdownSettingsHealthCenter = {...this.dropdownSettings, idField:'codigo', textField:'nombreCentroSalud'};  
      }
  
    ngOnInit() {  
      this.dparametrosReporte.fechaInicio =  dfechainicio;
      this.dparametrosReporte.fechaFin = dfechafin;
      this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
      this.getAllYearsSuppv();
      this.getDepartamentosUsuario(this.dusuario);
    }
  
    getAllYearsSuppv() { 
      this.suppvDTOService.getAllYearsSuppv().subscribe((response) => {
        this.dyears = response;
        this.dmonths = JSON.parse(mesesInt);
        this.dbrigades = JSON.parse(brigade);
        this.packageStatuss = JSON.parse(packageStatus);
        this.dtypeReports = JSON.parse(typeReport);
      });
    }
  
    selectYear(dyear) {
      if(dyear && Array.isArray(dyear)){
        this.dparametrosReporte.dyear = dyear.map(data => parseInt(data.gestion));
      }
    }
    
    selectMonth(dmonth) {
      if(dmonth && Array.isArray(dmonth)){
        this.dparametrosReporte.dmonth = dmonth.map(data => data.id);
  
      }
    }
  
    selectBrigades(dbrigade) {
      if(dbrigade && Array.isArray(dbrigade)){
        this.dparametrosReporte.dbrigade = dbrigade.map(data => data.id);
      }
    }
  
    showDetails(){
      this.dmunicipalitys = [];
      this.dhealthNetworks = [];
      this.dhealthSectors = [];
      this.dhealthLevels = [];
      this.dhealthCenters = [];
      
      if(this.mostrar == false){
        this.mostrar = true;
      }else{
        this.mostrar = false;
      }
    }
  
    getDepartamentosUsuario(dusuario) { 
      this.departamentoService.getAllDepartamentosUsuario(dusuario.idusuario).subscribe((response) => {
        this.ddepartments = response.departamentos;
      });
    }
  
    getAllMunicipalitys(ddepartament) {
      this.dparametrosReporte.dhealthNetwork = [];
      if(ddepartament && Array.isArray(ddepartament)){
        this.dparametrosReporte.ddepartament = ddepartament.map(data => data.codigo);
        this.municipioService.getAllMunicipalityAssignedByCodeDepartamento(this.dparametrosReporte.ddepartament).subscribe((response) => {
          this.dmunicipalitys = response;
        });
      }
    }
  
    getAllHealthNetworks(dmunicipality) {
      this.dparametrosReporte.dhealthCenter = [];
      if(dmunicipality && Array.isArray(dmunicipality)){
        this.dparametrosReporte.dmunicipality = dmunicipality.map(data => data.codigo);
        this.redSaludService.getAllHealthNetworkAssignedByCodeMunicipality(this.dparametrosReporte.dmunicipality).subscribe((response) => {
          this.dhealthNetworks = response;
        });
      }
    }
  
    getAllHealthCenters(dhealthNetwork) {
      if(dhealthNetwork && Array.isArray(dhealthNetwork)){
        this.dparametrosReporte.dhealthNetwork = dhealthNetwork.map(data => data.codigo);
        this.centroSaludService.getAllHealthCenterAssignedByCodeHealthNetwork(this.dparametrosReporte.dhealthNetwork).subscribe((response) => {
          this.dhealthCenters = response;        
          this.dhealthSectors = this.dhealthCenters.map(data => quitarAcentos(data.subsector));
          this.dhealthSectors = this.dhealthSectors.filter((elemento, index, arr) => arr.indexOf(elemento) === index);
  
          this.dhealthLevels = this.dhealthCenters.map(data => quitarAcentos(data.nivel));
          this.dhealthLevels = this.dhealthLevels.filter((elemento, index, arr) => arr.indexOf(elemento) === index);
        });
      }
    }
    
    selectHealthSector(dhealthSector) {
      if(dhealthSector && Array.isArray(dhealthSector)){
        this.dparametrosReporte.dhealthSector = dhealthSector;
      }
    }
    
    selectHealthLevel(dhealthLevel) {
      if(dhealthLevel && Array.isArray(dhealthLevel)){
        this.dparametrosReporte.dhealthLevel = dhealthLevel;
      }
    }
  
    selectHealthCenters(healthCenter) {
      if(healthCenter && Array.isArray(healthCenter)){
        this.dparametrosReporte.dhealthCenter = healthCenter.map(data => data.codigo);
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
      this.getMujeresGestantesHablitadas();
    }
  
    deletehijo(){
      var removetag = document.getElementById("pdfvizualizador");
      while (removetag.firstChild) {
        removetag.removeChild(removetag.firstChild);
      }
    }
  
    getMujeresGestantesHablitadas(){
      this.suppvService.getMujeresGestantesHablitadas(this.dparametrosReporte).subscribe( data=> {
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
      this.getMujeresGestantesHablitadasExcel();
    }
  
    getMujeresGestantesHablitadasExcel(){
      this.suppvService.getMujeresGestantesHablitadasExcel(this.dparametrosReporte).subscribe( data=> {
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
  