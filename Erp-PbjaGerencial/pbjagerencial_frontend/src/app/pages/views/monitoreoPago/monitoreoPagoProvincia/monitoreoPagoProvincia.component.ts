import { Component, OnInit } from '@angular/core';
import { NgbCalendar, NgbDatepickerI18n, NgbDateStruct, NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { danio, ddia, dfechafin, dfechainicio, dmes, formatdatepicker, verificadorFiltroReporte } from '../../../../config/constantes';
import { Departamento } from '../../../../entities/departamento';
import { ParametrosReporte } from '../../../../entities/parametrosReporte';
import { Provincia } from '../../../../entities/provincia';
import { Usuario } from '../../../../entities/usuario';
import { LoginService } from '../../login/login.service';
import { CustomDatepickerI18nService, I18n } from '../../services/datepicker-i18n.module';
import { ProvinciaService } from '../../services/provincia/provincia.service';
import { UsuarioService } from '../../usuario/usuario.service';
import { MonitoreoPagoService } from '../monitoreoPago.service';
import { DepartamentoService } from '../../services/departamento/departamento.service';

@Component({
  selector: 'app-monitoreoPagoProvincia',
  templateUrl: './monitoreoPagoProvincia.component.html',
  providers: [I18n,{provide: NgbDatepickerI18n, useClass: CustomDatepickerI18nService}]
})
export class MonitoreoPagoProvinciaComponent implements OnInit {

  tituloPanel :String = "Monitoreo Pago por Provincia";
  titulo: String;
  modalOptions:NgbModalOptions;
  fechainicio: NgbDateStruct;
  fechafin: NgbDateStruct;
  reporteURL: string;
  nombreReporte: string = 'MonitoreoPagoProvincia';
  formatdatepicker = formatdatepicker;

  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = false;
  carga: boolean = false;

  ddepartamentos: Departamento[];
  dprovincias: Provincia[];
  ddepartamento: Departamento;
  dprovincia: Provincia;
  /*Usuario*/
  dusuario: Usuario = new Usuario();
  
  constructor(private monitoreoPagoService: MonitoreoPagoService, private loginService : LoginService,
    private departamentoService: DepartamentoService, private provinciaService: ProvinciaService, private calendar: NgbCalendar,
    private ngModal:NgbModal,private usuarioService: UsuarioService) {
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
  }

  getDepartamentosUsuario(dusuario) { 
    this.departamentoService.getAllDepartamentosUsuario(dusuario.idusuario)
    .subscribe((response) => {
      this.ddepartamentos = response.departamentos;
    });
  }

  getAllProvincias(departamento) {
    this.dparametrosReporte.provincia = "undefined";
    if(departamento === undefined || departamento === "undefined"){
      this.dprovincias = [];
    }else{
      this.provinciaService.getAllProvincias(departamento.codigo)
      .subscribe((response) => {
        this.dprovincias = response;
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
    this.getMonitoreoPagoProvincia();
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getMonitoreoPagoProvincia(){
    this.monitoreoPagoService.getMonitoreoPagoProvincia(this.dparametrosReporte).subscribe( data=> {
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
    this.getMonitoreoPagoProvinciaExcel();
  }

  getMonitoreoPagoProvinciaExcel(){
    this.monitoreoPagoService.getMonitoreoPagoProvinciaExcel(this.dparametrosReporte).subscribe( data=> {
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
