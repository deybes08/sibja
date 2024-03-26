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
import { DepartamentoService } from '../../services/departamento/departamento.service';

@Component({
  selector: 'app-observacionAtendidaActDepto',
  templateUrl: './observacionAtendidaActDepto.component.html'
})
export class ObservacionAtendidaActDeptoComponent implements OnInit {

  tituloPanel :String = "Observaciones Atendidas entre Activaciones x Departamento";
  titulo: String;
  reporteURL: string;
  nombreReporte: string = 'ObservacionAtendidaActDepartamento';

  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = false;
  carga: boolean = false;

  dactivacions: MesActivacionDTO[];
  dactivacion: MesActivacionDTO;

  ddepartamentos: Departamento[];
  dprovincias: Provincia[];
  dmunicipios: Municipio[];
  ddepartamento: Departamento;
  dprovincia: Provincia;
  dmunicipio: Municipio;

  /*Usuario*/
  dusuario: Usuario = new Usuario();
  dtipoactivacions = [];
  dtipoactivacion: string;

  dgestions: GestionActivacionDTO[];
  dgestion: string;

  constructor(private activacionService: ActivacionService, private loginService : LoginService,private usuarioService: UsuarioService,
    private departamentoService: DepartamentoService, private provinciaService: ProvinciaService, private municipioService: MunicipioService) {

    }

  ngOnInit() {   
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
    this.getGestionActivacion();
    this.getDepartamentosUsuario(this.dusuario);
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
    this.ddepartamento = undefined;

    if(this.dgestion === undefined || this.dgestion === "undefined"){
      this.dactivacions = [];
      this.dprovincias = [];
      this.dmunicipios = [];
    }else{
      this.activacionService.getMesActivacion(this.dgestion)
      .subscribe((response) => {
        this.dactivacions = response;
        this.dprovincias = [];
        this.dmunicipios = [];
      });
    }
  }

  getDepartamentosUsuario(dusuario) { 
    this.departamentoService.getAllDepartamentosUsuario(dusuario.idusuario)
    .subscribe((response) => {
      this.ddepartamentos = response.departamentos;
    });
  }

  getAllProvincias(departamento) {
    this.dparametrosReporte.provincia = "undefined";
    this.dparametrosReporte.municipio = "undefined";
    if(departamento === undefined || departamento === "undefined"){
      this.dprovincias = [];
      this.dmunicipios = [];
    }else{
      this.provinciaService.getAllProvincias(departamento.codigo)
      .subscribe((response) => {
        this.dprovincias = response;
        this.dmunicipios = [];
      });
    }
  }

  getAllMunicipios(provincia) {    
    this.dparametrosReporte.municipio = "undefined";
    if(provincia === undefined || provincia === "undefined"){
      this.dmunicipios = [];
    }else{
      this.municipioService.getAllMunicipios(provincia.id)
      .subscribe((response) => {
        this.dmunicipios = response;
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
    this.getSeguimientoObsActivacion();
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getSeguimientoObsActivacion(){
    this.activacionService.getSeguimientoObsAtendidasDepto(this.dparametrosReporte).subscribe( data=> {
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
    this.getSeguimientoObsActivacionExcel();
  }

  getSeguimientoObsActivacionExcel(){
    this.activacionService.getSeguimientoObsActivacionExcel(this.dparametrosReporte).subscribe( data=> {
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