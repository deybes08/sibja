import { Component, OnInit } from '@angular/core';
import { NgbDateStruct, NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { formatdatepicker, gestiones, meses, verificadorFiltroReporte } from '../../../../config/constantes';
import { Departamento } from '../../../../entities/departamento';
import { Municipio } from '../../../../entities/municipio';
import { ParametrosReporte } from '../../../../entities/parametrosReporte';
import { Provincia } from '../../../../entities/provincia';
import { LoginService } from '../../login/login.service';
import { DepartamentoService } from '../../services/departamento/departamento.service';
import { MunicipioService } from '../../services/municipio/municipio.service';
import { ProvinciaService } from '../../services/provincia/provincia.service';
import { RankingPagoService } from '../rankingPago.service';

@Component({
  selector: 'app-rankingPagoMunicipio',
  templateUrl: './rankingPagoMunicipio.component.html'
})
export class RankingPagoMunicipioComponent implements OnInit {

  tituloPanel :String = "Ranking Pago por Municipio";
  titulo: String;
  modalOptions:NgbModalOptions;
  model: NgbDateStruct;
  reporteURL: string;
  nombreReporte: string = 'RankingPagoMunicipio';
  formatdatepicker = formatdatepicker;

  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = false;
  carga: boolean = false;

  dgestions = [];
  dmeses = [];
  ddepartamentos: Departamento[];
  dprovincias: Provincia[];
  dmunicipios: Municipio[];
  ddepartamento: Departamento;
  dprovincia: Provincia;
  dmunicipio: Municipio;
  
  constructor(private rankingPagoService: RankingPagoService, private loginService : LoginService,private departamentoService: DepartamentoService,
     private provinciaService: ProvinciaService, private municipioService: MunicipioService, private ngModal:NgbModal) {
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
    this.getAllDepartamentos();
  }

  getAllDepartamentos() {
    this.departamentoService.getAllDepartamentos()
    .subscribe((response) => {
      this.ddepartamentos = response;
    });
  }

  getAllProvincias(departamento) {
    this.provinciaService.getAllProvincias(departamento.id)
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

  getCargarReporte(tipo:string){
    this.dparametrosReporte.tipo = tipo;
    this.dparametrosReporte.usuario = this.loginService.usuario.usuario;
    this.dparametrosReporte = verificadorFiltroReporte(this.dparametrosReporte);
    this.carga = true;
    this.deletehijo();
    this.getRankingPagoMunicipio();
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getRankingPagoMunicipio(){
    this.rankingPagoService.getRankingPagoMunicipio(this.dparametrosReporte).subscribe( data=> {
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
    this.getRankingPagoMunicipioExcel();
  }

  getRankingPagoMunicipioExcel(){
    this.rankingPagoService.getRankingPagoMunicipioExcel(this.dparametrosReporte).subscribe( data=> {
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

    this.dparametrosReporte = new ParametrosReporte();
    this.ddepartamento = new Departamento();
    this.dprovincia = new Provincia();
    this.dmunicipio = new Municipio();
    this.deshabilitar = false;
  }  

  habilitarfecha(valor){
    if(valor.toString() != 'undefined'){
      this.deshabilitar = true;
    } 
    if (valor.toString() == 'undefined'){
      this.deshabilitar = false;
    }
  }

}
