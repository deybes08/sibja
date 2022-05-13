import { Component, OnInit } from '@angular/core';
import { NgbDateStruct, NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { formatdatepicker, gestiones, meses, verificadorFiltroReporte } from '../../../../config/constantes';
import { Departamento } from '../../../../entities/departamento';
import { ParametrosReporte } from '../../../../entities/parametrosReporte';
import { RedSalud } from '../../../../entities/redSalud';
import { LoginService } from '../../login/login.service';
import { DepartamentoService } from '../../services/departamento/departamento.service';
import { RedSaludService } from '../../services/redSalud/redSalud.service';
import { RankingPagoService } from '../rankingPago.service';

@Component({
  selector: 'app-rankingPagoRedSalud',
  templateUrl: './rankingPagoRedSalud.component.html'
})
export class RankingPagoRedSaludComponent implements OnInit {

  tituloPanel :String = "Ranking Pago por Red de Salud";
  titulo: String;
  modalOptions:NgbModalOptions;
  model: NgbDateStruct;
  reporteURL: string;
  nombreReporte: string = 'RankingPagoRedSalud';
  formatdatepicker = formatdatepicker;

  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = false;
  carga: boolean = false;

  dgestions = [];
  dmeses = [];
  ddepartamentos: Departamento[];
  dredSaluds: RedSalud[];
  ddepartamento: Departamento;
  dredSalud: RedSalud;
  
  constructor(private rankingPagoService: RankingPagoService, private loginService : LoginService, private departamentoService: DepartamentoService,
    private redSaludService: RedSaludService, private ngModal:NgbModal) {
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

  getAllRedSaluds(departamento) {
    this.redSaludService.getAllRedSaluds(departamento.id)
    .subscribe((response) => {
      this.dredSaluds = response;
    });
  }

  getCargarReporte(tipo:string){
    this.dparametrosReporte.tipo = tipo;
    this.dparametrosReporte.usuario = this.loginService.usuario.usuario;
    this.dparametrosReporte = verificadorFiltroReporte(this.dparametrosReporte);
    this.carga = true;
    this.deletehijo();
    this.getRankingPagoRedSalud();
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getRankingPagoRedSalud(){
    this.rankingPagoService.getRankingPagoRedSalud(this.dparametrosReporte).subscribe( data=> {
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
    this.getRankingPagoRedSaludExcel();
  }

  getRankingPagoRedSaludExcel(){
    this.rankingPagoService.getRankingPagoRedSaludExcel(this.dparametrosReporte).subscribe( data=> {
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
    this.dredSalud = new RedSalud();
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
