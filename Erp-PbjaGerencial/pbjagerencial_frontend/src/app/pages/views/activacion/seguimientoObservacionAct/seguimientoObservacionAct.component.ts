import { ObsActivacionDTO } from './../../../../entities/obsActivacionDTO';
import { GestionActivacionDTO } from './../../../../entities/gestionActivacionDTO';
import { Component, OnInit } from '@angular/core';
import { verificadorFiltroReporte } from '../../../../config/constantes';
import { Activacion } from '../../../../entities/activacion';
import { CentroSalud } from '../../../../entities/centroSalud';
import { Departamento } from '../../../../entities/departamento';
import { ParametrosReporte } from '../../../../entities/parametrosReporte';
import { RedSalud } from '../../../../entities/redSalud';
import { Usuario } from '../../../../entities/usuario';
import { LoginService } from '../../login/login.service';
import { CentroSaludService } from '../../services/centroSalud/centroSalud.service';
import { RedSaludService } from '../../services/redSalud/redSalud.service';
import { UsuarioService } from '../../usuario/usuario.service';
import { ActivacionService } from '../activacion.service';
import { DepartamentoService } from '../../services/departamento/departamento.service';

@Component({
  selector: 'app-seguimientoObservacionAct',
  templateUrl: './seguimientoObservacionAct.component.html',
  styles: [`nz-select {
    width: 60%;
  }`]
})
export class SeguimientoObservacionActComponent implements OnInit {

  tituloPanel :String = "Seguimiento a Observaciones x Activacion";
  titulo: String;
  reporteURL: string;
  nombreReporte: string = 'DeudaEstablecimientoRedSalud';

  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = false;
  carga: boolean = false;

  dactivacions: Activacion[];
  dactivacion: Activacion;
  ddepartamentos: Departamento[];
  dredSaluds: RedSalud[];
  dcentroSaluds: CentroSalud[];
  ddepartamento: Departamento;
  dredSalud: RedSalud;
  dcentroSalud: CentroSalud;
  /*Usuario*/
  dusuario: Usuario = new Usuario();
  dtipoactivacions = [];
  dtipoactivacion: string;

  dgestions: GestionActivacionDTO[];
  dgestion: string;

  dObsActivacions: ObsActivacionDTO[];
  dObsActivacion: ObsActivacionDTO;

  constructor(private activacionService: ActivacionService, private loginService : LoginService,private usuarioService: UsuarioService,
    private departamentoService: DepartamentoService, private redSaludService: RedSaludService, private centroSaludService: CentroSaludService) {
    }

  ngOnInit() {   
    this.dtipoactivacions = [{id:'Sintesis',desc:'Activacion por Sintesis'},{id:'Abono',desc:'Activacion por Abono'}];
    this.getGestionActivacion();
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
    this.getDepartamentosUsuario(this.dusuario);
  }

  getGestionActivacion() { 
    this.activacionService.getGestionActivacion()
    .subscribe((response) => {
      this.dgestions = response;
    });
  }

  getTipoActivacion() { 
    this.dparametrosReporte.idactivacion = 0;
    this.dtipoactivacion = "undefined";

    if(this.dgestion === undefined || this.dgestion === "undefined"){
      this.dtipoactivacions = [];
      this.dactivacions = [];
    }else{
      this.dtipoactivacions = [{id:'Sintesis',desc:'Activacion por Sintesis'},{id:'Abono',desc:'Activacion por Abono'}];
      this.dactivacions = [];
    }
  }

  getActivacionTipo() { 
    this.activacionService.getTipoActivacion(this.dtipoactivacion, this.dgestion)
    .subscribe((response) => {
      this.dactivacions = response;
    });
  }

  getObsActivacion(dactivacion) { 
    this.activacionService.getObservacionActivacion(dactivacion.idActivacion)
    .subscribe((response) => {
      this.dObsActivacions = response;
    });
  }

  getParametroObs(dobservacion){
    if(dobservacion.tipo == 'beneficiario'){
      this.dparametrosReporte.obsBeneficiario = dobservacion.observacion;
      this.dparametrosReporte.obsTitular = '';
    }else if(dobservacion.tipo == 'titular'){
      this.dparametrosReporte.obsBeneficiario = '';
      this.dparametrosReporte.obsTitular = dobservacion.observacion;
    }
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
      this.redSaludService.getAllRedSaluds(departamento.codigo)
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
    this.getSeguimientoObservacionActivacion();
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getSeguimientoObservacionActivacion(){
    this.activacionService.getSeguimientoObservacionActivacion(this.dparametrosReporte).subscribe( data=> {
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
    this.getSeguimientoObservacionActivacionExcel();
  }

  getSeguimientoObservacionActivacionExcel(){
    this.activacionService.getSeguimientoObservacionActivacionExcel(this.dparametrosReporte).subscribe( data=> {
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
