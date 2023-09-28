import { Component, OnInit } from '@angular/core';
import { verificadorFiltroReporte } from '../../../../config/constantes';
import { Departamento } from '../../../../entities/departamento';
import { ParametrosReporte } from '../../../../entities/parametrosReporte';
import { Usuario } from '../../../../entities/usuario';
import { LoginService } from '../../login/login.service';
import { UsuarioService } from '../../usuario/usuario.service';
import { ActivacionService } from '../activacion.service';
import { MesActivacionDTO } from '../../../../entities/mesActivacionDTO';
import { Municipio } from '../../../../entities/municipio';
import { Provincia } from '../../../../entities/provincia';
import { MunicipioService } from '../../services/municipio/municipio.service';
import { ProvinciaService } from '../../services/provincia/provincia.service';
import { GestionActivacionDTO } from '../../../../entities/gestionActivacionDTO';

@Component({
  selector: 'app-observacionAtendidaActResumen',
  templateUrl: './observacionAtendidaActResumen.component.html'
})
export class ObservacionAtendidaActResumenComponent implements OnInit {

  tituloPanel :String = "Observaciones Atendidas entre Activaciones Resumen General";
  titulo: String;
  reporteURL: string;
  nombreReporte: string = 'ObservacionAtendidaActResumenGeneral';

  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = false;
  carga: boolean = false;

  dactivacions: MesActivacionDTO[];
  dactivacion: MesActivacionDTO;

  dtipoReportes = [];
  dtipoReporte;

  /*Usuario*/
  dusuario: Usuario = new Usuario();
  dtipoactivacions = [];
  dtipoactivacion: string;

  dgestions: GestionActivacionDTO[];
  dgestion: string;

  constructor(private activacionService: ActivacionService, private loginService : LoginService,private usuarioService: UsuarioService,
    private provinciaService: ProvinciaService, private municipioService: MunicipioService) {

    }

  ngOnInit() {   
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
    this.getGestionActivacion();
    this.dtipoReportes = [];
  }    

  getGestionActivacion() { 
    this.activacionService.getGestionActivacion()
    .subscribe((response) => {
      this.dgestions = response;
    });
  }

  getMesActivacion() { 
    this.dparametrosReporte.mes = "undefined";
    this.dparametrosReporte.departamento = "undefined";
    this.dparametrosReporte.provincia = "undefined";
    this.dparametrosReporte.municipio = "undefined";
    this.dtipoReporte = undefined;

    if(this.dgestion === undefined || this.dgestion === "undefined"){
      this.dactivacions = [];
      this.dtipoReportes = [];
    }else{
      this.activacionService.getMesActivacion(this.dgestion)
      .subscribe((response) => {
        this.dactivacions = response;
        this.dtipoReportes = [{id:'resumenGeneralAtendidas',desc:'Resumen General Atendidas'},{id:'resumenGeneralObs',desc:'Resumen General Observaciones'}];
      });
    }
  }

  getCargarReporte(tipo:string,reporte:string){
    this.dparametrosReporte.tipo = tipo;
    this.dparametrosReporte.usuario = this.loginService.usuario.usuario;
    this.dparametrosReporte = verificadorFiltroReporte(this.dparametrosReporte);
    this.carga = true;
    if(tipo === 'pdf'){
      this.deletehijo();
    }

    if(reporte === 'resumenGeneralAtendidas'){
      this.getSeguimientoObsAtendidasResumenGeneral();
    }else{
      this.getSeguimientoObsResumenGeneral();
    }

  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getSeguimientoObsAtendidasResumenGeneral(){
    this.activacionService.getSeguimientoObsAtendidasResumenGeneral(this.dparametrosReporte).subscribe( data=> {
      const file = new Blob([data], { type: 'application/'+this.dparametrosReporte.tipo });
      this.reporteURL = window.URL.createObjectURL(file);
      this.carga = false;
      this.visualizarReporte();
    })
  }

  getSeguimientoObsResumenGeneral(){
    this.activacionService.getSeguimientoObsResumenGeneral(this.dparametrosReporte).subscribe( data=> {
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