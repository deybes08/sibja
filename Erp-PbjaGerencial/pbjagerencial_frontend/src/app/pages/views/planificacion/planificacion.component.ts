import { Component, OnInit } from '@angular/core';
import { NgbDateStruct, NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { formatdatepicker, gestiones, meses, verificadorFiltroReporte } from '../../../config/constantes';
import { CentroSalud } from '../../../entities/centroSalud';
import { Departamento } from '../../../entities/departamento';
import { Municipio } from '../../../entities/municipio';
import { ParametrosReporte } from '../../../entities/parametrosReporte';
import { Provincia } from '../../../entities/provincia';
import { RedSalud } from '../../../entities/redSalud';
import { Usuario } from '../../../entities/usuario';
import { LoginService } from '../login/login.service';
import { CentroSaludService } from '../services/centroSalud/centroSalud.service';
import { MunicipioService } from '../services/municipio/municipio.service';
import { ProvinciaService } from '../services/provincia/provincia.service';
import { RedSaludService } from '../services/redSalud/redSalud.service';
import { UsuarioService } from '../usuario/usuario.service';
import { PlanificacionService } from './planificacion.service';
import { DepartamentoService } from '../services/departamento/departamento.service';
@Component({
  selector: 'app-planificacion',
  templateUrl: './planificacion.component.html'
})
export class PlanificacionComponent implements OnInit {

  tituloPanel :String = "Reportes Planificacion";
  titulo: String;
  modalOptions:NgbModalOptions;
  model: NgbDateStruct;
  reporteURL: string;
  nombreReporte: string;
  formatdatepicker = formatdatepicker;

  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = false;

  dgestions = [];
  dmeses = [];
  ddepartamentos: Departamento[];
  dprovincias: Provincia[];
  dmunicipios: Municipio[];
  dredSaluds: RedSalud[];
  dcentroSaluds: CentroSalud[];
  ddepartamento: Departamento;
  dprovincia: Provincia;
  dmunicipio: Municipio;
  dredSalud: RedSalud;
  dcentroSalud: CentroSalud;
  /*Usuario*/
  dusuario: Usuario = new Usuario();

  constructor(private planificacionService: PlanificacionService, private loginService : LoginService, 
    private provinciaService: ProvinciaService,private municipioService: MunicipioService,private redSaludService: RedSaludService,
    private departamentoService: DepartamentoService, private centroSaludService: CentroSaludService, private ngModal:NgbModal,private usuarioService: UsuarioService) {
      this.modalOptions = {
        backdrop: 'static',
        size:'xl',
        backdropClass: 'customBackdrop',      
        keyboard: false
      };
    }

  ngOnInit() {    

    this.dgestions = JSON.parse(gestiones);
    this.dmeses = JSON.parse(meses);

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
    this.provinciaService.getAllProvincias(departamento.codigo)
    .subscribe((response) => {
      this.dprovincias = response;
    });
  }

  getAllMunicipios(provincia) {
    this.municipioService.getAllMunicipios(provincia.id)
    .subscribe((response) => {
      this.dmunicipios = response;
    });
  }

  getAllRedSaluds(departamento) {
    this.redSaludService.getAllRedSaluds(departamento.codigo)
    .subscribe((response) => {
      this.dredSaluds = response;
    });
  }

  getAllCentroSaluds(munucipio,redSalud) {
    this.centroSaludService.getAllCentroSaluds(munucipio.id,redSalud.id)
    .subscribe((response) => {
      this.dcentroSaluds = response;
    });
  }

  /*verificarBusqueda(){
    let valor;
    if (this.buscar == null || this.buscar === "" || this.buscar === undefined) {
      valor = "*";
    } else {
      valor = this.buscar;
    }

    return valor;
  }*/


  mostrarReporte(nombreReporte:string, tituloReporte:string, am) {
    this.titulo = "Reporte - " + tituloReporte;
    this.nombreReporte = nombreReporte;
    this.ngModal.open(am, this.modalOptions);
  }

  getCargarReporte(tipo:string){
    this.dparametrosReporte.tipo = tipo;
    this.dparametrosReporte = verificadorFiltroReporte(this.dparametrosReporte);
    console.log(this.dparametrosReporte);

    switch (this.nombreReporte) {
      case 'MadresInscritas':
          this.getReporteMadresInscritas();
        break;
    
      case 'MadresCPN':
          this.getReporteMadresCPN();
        break;
    }
  }

  visualizarReporte(){
    if(this.dparametrosReporte.tipo == 'pdf'){
      /*Elimina al hijo*/
      var removetag = document.getElementById("pdfvizualizador");
      while (removetag.firstChild) {
        removetag.removeChild(removetag.firstChild);
      }

      /*Crea un hijo */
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

  ///reportes 
  getReporteMadresInscritas(){
    this.planificacionService.getMadresInscritas(this.dparametrosReporte).subscribe( data=> {
      const file = new Blob([data], { type: 'application/'+this.dparametrosReporte.tipo });
      this.reporteURL = window.URL.createObjectURL(file);
      this.visualizarReporte();
    })
  }

  getReporteMadresCPN(){
    this.planificacionService.getReporteMadresCPN(this.dparametrosReporte).subscribe( data=> {
      const file = new Blob([data], { type: 'application/'+this.dparametrosReporte.tipo });
      this.reporteURL = window.URL.createObjectURL(file);
      this.visualizarReporte();
    })
  }

  habilitarfecha(valor){
    if(valor.toString() != 'undefined'){
      this.deshabilitar = true;
    } 
    if (valor.toString() == 'undefined'){
      this.deshabilitar = false;
    }
  }

  close(): void {
    this.ngModal.dismissAll();
    this.dparametrosReporte = new ParametrosReporte();
    this.ddepartamento = new Departamento();
    this.dprovincia = new Provincia();
    this.dmunicipio = new Municipio();
    this.dredSalud = new RedSalud();
    this.dcentroSalud = new CentroSalud();

    const fechainicio = document.getElementById("fechai");
    fechainicio.setAttribute('value',' ');
  }
}
