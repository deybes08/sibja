import { Component, OnInit, ViewEncapsulation } from '@angular/core';
import { DomSanitizer, SafeUrl } from '@angular/platform-browser';
import { Router } from '@angular/router';
import { stackedCharOptionsMultiBarChartCantidad, stackedChartOptionsAreaChartCantidad, stackedChartOptionsAreaChartMonto, stackedChartOptionsMultiBarChartMonto } from '../../../config/configuracionChars';
import { dfechafin, dfechainicio, nombremes } from '../../../config/constantes';
import { ActivacionPagosDTO } from '../../../entities/activacionPagosDTO';
import { ActivacionPagosDTOMes } from '../../../entities/activacionPagosDTOMes';
import { LoginService } from '../login/login.service';
import { HomeService } from './home.service';

declare let d3: any;
@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
    // include original styles
  styleUrls: [
    '../../../../../node_modules/nvd3/build/nv.d3.css'
  ],
  encapsulation: ViewEncapsulation.None
})

export class HomeComponent implements OnInit {
 
  total:number;
  dActivacions :ActivacionPagosDTOMes[];
  dActivacion :ActivacionPagosDTOMes;
  dPagos :ActivacionPagosDTO[];
  dPago :ActivacionPagosDTO;

  tituloPanel :String = "BIENVENIDO - PBJA GERENCIAL";
  url: String = "localhost:4400";

  fechaInicio = dfechainicio; 
  fechaFin = dfechafin; 

  //chars

  stackedChartDataPagosMonto;
  stackedChartOptionsPagosMonto;

  stackedChartDataActivacionMonto;
  stackedChartOptionsActivacionMonto;

  stackedChartDataPagosCantidad;
  stackedChartOptionsPagosCantidad;

  stackedChartDataActivacionCantidad;
  stackedCharOptionsActivacionCantidad;
  

  donutChartOptions;
  donutChartData;


  constructor(private loginService: LoginService,private router: Router,private homeService: HomeService, private sanitizer:DomSanitizer) { 
  }

  ngOnInit() {

    this.getpagosSintesis();
    this.getacivacionSintesisxMes();
    this.initializeChart();

  }
 
  //graficos chart
  initializeChart(){

    //chars 
    this.stackedChartOptionsPagosMonto = stackedChartOptionsAreaChartMonto;

    this.stackedChartOptionsPagosCantidad = stackedChartOptionsAreaChartCantidad;

    this.stackedChartOptionsActivacionMonto = stackedChartOptionsMultiBarChartMonto;

    this.stackedCharOptionsActivacionCantidad = stackedCharOptionsMultiBarChartCantidad;

  }

  getpagosSintesis(){
    this.homeService.getpagosSintesis(this.fechaInicio,this.fechaFin).subscribe((response) => {
      this.dPagos = response;

      this.stackedChartDataPagosMonto = [];
      let cis_M=[], cpn_M=[], cpp_M=[];
      this.stackedChartDataPagosCantidad = [];
      let cis_C=[], cpn_C=[], cpp_C=[];
      for(const i of this.dPagos){
        cis_M.push([i.fecha,i.cis_M]);
        cpn_M.push([i.fecha,i.cpn_M]);
        cpp_M.push([i.fecha,i.cpp_M]);

        cis_C.push([i.fecha,i.cis_C]);
        cpn_C.push([i.fecha,i.cpn_C]);
        cpp_C.push([i.fecha,i.cpp_C]);
      }

      this.stackedChartDataPagosMonto.push({"key":"CIS" ,"color":"#5AC8FA","values":cis_M},
      {"key":"CPN","color": "#348fe2","values":cpn_M},
      {"key":"CPP","color": "#00ACAC","values":cpp_M});

      this.stackedChartDataPagosCantidad.push({"key":"CIS" ,"color":"#5AC8FA","values":cis_C},
      {"key":"CPN","color": "#348fe2","values":cpn_C},
      {"key":"CPP","color": "#00ACAC","values":cpp_C});
    });
  }

  getacivacionSintesisxMes(){
    this.homeService.getacivacionSintesisxMes(this.fechaInicio,this.fechaFin).subscribe((response) => {
      this.dActivacions = response;

      this.stackedChartDataActivacionMonto = [];
      let cis_M=[], cpn_M=[], cpp_M=[];
      this.stackedChartDataActivacionCantidad = [];
      let cis_C=[], cpn_C=[], cpp_C=[];
      for(const i of this.dActivacions){
        cis_M.push({"label": i.mes,"value": i.cis_M});
        cpn_M.push({"label": i.mes,"value": i.cpn_M});
        cpp_M.push({"label": i.mes,"value": i.cpp_M});

        cis_C.push({"label": i.mes,"value": i.cis_C});
        cpn_C.push({"label": i.mes,"value": i.cpn_C});
        cpp_C.push({"label": i.mes,"value": i.cpp_C});
      }

      this.stackedChartDataActivacionMonto.push({"key":"CIS" ,"color":"#5AC8FA","values":cis_M},
      {"key":"CPN","color": "#348fe2","values":cpn_M},
      {"key":"CPP","color": "#00ACAC","values":cpp_M});

      this.stackedChartDataActivacionCantidad.push({"key":"CIS" ,"color":"#5AC8FA","values":cis_C},
      {"key":"CPN","color": "#348fe2","values":cpn_C},
      {"key":"CPP","color": "#00ACAC","values":cpp_C});
    });
  }

  getLink(url:string):SafeUrl {
    //window.location.href=url
    return this.sanitizer.bypassSecurityTrustUrl(url);
}

  sanitize(url:string){
    //return window.location.href = 'http://'+url;
    return this.sanitizer.bypassSecurityTrustUrl(url);
  }
  
}