import { Component, OnInit } from '@angular/core';
import { NgbCalendar, NgbDatepickerI18n, NgbDateStruct, NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { danio, ddia, dfechafin, dfechainicio, dmes, formatdatepicker, verificadorFiltroReporte } from './../../../../../config/constantes'
import { ParametrosReporte } from './../../../../../entities/parametrosReporte';
import { LoginService } from '../../../login/login.service';
import { Departamento } from '../../../../../entities/departamento';
import { Usuario } from '../../../../../entities/usuario';
import { CentroSaludService } from '../../../services/centro-salud/centro-salud.service';
import { UsuarioService } from '../../../usuario/usuario.service';
import { ReportesService } from './../reportes.service';
import { CustomDatepickerI18nService, I18n} from '../../../../../config/datepicker-i18n.module';
import { PuntoDistribucionSedem } from '../../../../../entities/suppv/puntoDistribucionSedem';
import { PuntoDistribucionService } from '../../punto-distribucion/punto-distribucion.service';
import { IDropdownSettings } from 'ng-multiselect-dropdown';


@Component({
  selector: 'app-paquetesEntregadosBeneficiaria',
  templateUrl: './paquetesEntregadosBeneficiaria.component.html',
  providers: [I18n,{provide: NgbDatepickerI18n, useClass: CustomDatepickerI18nService}],
  styles: [`nz-select {
    width: 50%;
  }`]
})
export class PaquetesEntregadosBeneficiariaComponent implements OnInit {

  tituloPanel :String = "Paquetes Entregados SUPPV";
  titulo: String;
  modalOptions:NgbModalOptions;
  fechainicio: NgbDateStruct;
  fechafin: NgbDateStruct;
  reporteURL: string;
  nombreReporte: string = 'PaquetesEntregadosSUPPV';
  formatdatepicker = formatdatepicker;
  dropdownSettings:IDropdownSettings = {};
  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = false;
  carga: boolean = false;

  ddepartamentos: Departamento[];
  puntoSedem: PuntoDistribucionSedem[];
  puntosSedem:PuntoDistribucionSedem[];
  ddepartamento: Departamento;

  dropdownSettingsPoints:IDropdownSettings = {};
  mostrar: Boolean = false;

  progreso: number = 0;
  /*Usuario*/
  dusuario: Usuario = new Usuario();


  constructor(private reportesService: ReportesService, private loginService : LoginService,
    private puntoSedemService: PuntoDistribucionService, private centroSaludService: CentroSaludService, private calendar: NgbCalendar,
    private ngModal:NgbModal,private usuarioService: UsuarioService) {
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

  this.dropdownSettingsPoints = {...this.dropdownSettings, idField:'idPuntoDistribucionSedem', textField:'nombre'};  
  }

  ngOnInit() {   
    this.dparametrosReporte.fechaInicio =  dfechainicio;
    this.dparametrosReporte.fechaFin = dfechafin;
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
    this.getDepartamentosUsuario(this.dusuario);
  }


  showDetails(){
    this.puntoSedem = [];
    
    if(this.mostrar == false){
      this.mostrar = true;
    }else{
      this.mostrar = false;
    }
  }
  getDepartamentosUsuario(dusuario) { 
    this.usuarioService.getAllDepartamentosUsuario(dusuario.idusuario)
    .subscribe((response) => {
      this.ddepartamentos = response.departamentos;
    });
  }

  getAllPuntoSedem(departamento) {
     if(departamento === undefined || departamento === "undefined"){
      this.puntoSedem = [];
     }else{
      this.puntoSedemService.getAllPuntoSedemDistribucion(departamento)
      .subscribe((response) => {
        this.puntoSedem = response;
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
    this.getPaquetesEntregadosBeneficiaria();
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getPaquetesEntregadosBeneficiaria(){
    this.reportesService.getPaquetesEntregadosBeneficiaria(this.dparametrosReporte).subscribe( data=> {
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
    this.getPaquetesEntregadosBeneficiariaExcel();
  }


  selectPuntos(puntosSedem) {
    if(puntosSedem && Array.isArray(puntosSedem)){
      this.dparametrosReporte.puntoSedem = puntosSedem.map(data => data.idPuntoDistribucionSedem);
    }
  }
  getPaquetesEntregadosBeneficiariaExcel(){
    this.reportesService.getPaquetesEntregadosBeneficiariaExcel(this.dparametrosReporte).subscribe( data=> {
      const file = new Blob([data], { type: 'application/'+this.dparametrosReporte.tipo });

      console.log('la extension es',this.dparametrosReporte.tipo);
      this.reporteURL = window.URL.createObjectURL(file);
      this.carga = false;
      this.visualizarReporte();
    })
  }

  visualizarReporte(){
   if(this.dparametrosReporte.tipo == 'pdf'){
    console.log('parametros reporte', this.dparametrosReporte);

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
