import { Component, OnInit } from '@angular/core';
import { NgbDateStruct, NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { formatdatepicker, gestiones, meses, verificadorFiltroReporte } from '../../../../config/constantes';
import { CentroSalud } from '../../../../entities/centroSalud';
import { Departamento } from '../../../../entities/departamento';
import { Medico } from '../../../../entities/medico';
import { ParametrosReporte } from '../../../../entities/parametrosReporte';
import { RedSalud } from '../../../../entities/redSalud';
import { LoginService } from '../../login/login.service';
import { CentroSaludService } from '../../services/centroSalud/centroSalud.service';
import { DepartamentoService } from '../../services/departamento/departamento.service';
import { MedicoService } from '../../services/medico/medico.service';
import { RedSaludService } from '../../services/redSalud/redSalud.service';
import { RankingPagoService } from '../rankingPago.service';

@Component({
  selector: 'app-rankingPagoMedico',
  templateUrl: './rankingPagoMedico.component.html'
})
export class RankingPagoMedicoComponent implements OnInit {

  tituloPanel :String = "Ranking Pago por Medico";
  titulo: String;
  modalOptions:NgbModalOptions;
  model: NgbDateStruct;
  reporteURL: string;
  nombreReporte: string = 'RankingPagoMedico';
  formatdatepicker = formatdatepicker;

  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = false;
  carga: boolean = false;

  dgestions = [];
  dmeses = [];
  ddepartamentos: Departamento[];
  dredSaluds: RedSalud[];
  dcentroSaluds: CentroSalud[];
  dmedicos: Medico[];
  ddepartamento: Departamento;
  dredSalud: RedSalud;
  dcentroSalud: CentroSalud;
  dmedico: Medico;
  
  constructor(private rankingPagoService: RankingPagoService, private loginService : LoginService, private departamentoService: DepartamentoService,
    private redSaludService: RedSaludService, private centroSaludService: CentroSaludService, private medicoService: MedicoService, ngModal:NgbModal) {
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
    this.getAllMedicos();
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

  getAllCentroSaluds(redSalud) {
    this.centroSaludService.getAllCentroSaludsRedSalud(redSalud.id)
    .subscribe((response) => {
      this.dcentroSaluds = response;
    });
  }

  getAllMedicos() {
    this.medicoService.getAllMedicos()
    .subscribe((response) => {
      this.dmedicos = response;
    });
  }

  getCargarReporte(tipo:string){
    this.dparametrosReporte.tipo = tipo;
    this.dparametrosReporte.usuario = this.loginService.usuario.usuario;
    this.dparametrosReporte = verificadorFiltroReporte(this.dparametrosReporte);
    console.log(this.dparametrosReporte);
    this.carga = true;
    this.deletehijo();
    this.getRankingPagoMedico();
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getRankingPagoMedico(){
    this.rankingPagoService.getRankingPagoMedico(this.dparametrosReporte).subscribe( data=> {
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
    this.getRankingPagoMedicoExcel();
  }

  getRankingPagoMedicoExcel(){
    this.rankingPagoService.getRankingPagoMedicoExcel(this.dparametrosReporte).subscribe( data=> {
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
    this.dcentroSalud = new CentroSalud();
    this.dmedico = new Medico();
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

