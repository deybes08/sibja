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

  url: String = "localhost:4400";

  fechaInicio = dfechainicio; 
  fechaFin = dfechafin; 
  presupuestoInsc = 187398327;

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
  donutChartDataInscritos;
  donutChartDataActivacionPago;
  donutChartDataPresupuesto;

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

    this.donutChartOptions = {
      chart: {
        type: 'pieChart',
        height: 270,
        x: function(d){return d.key;},
        y: function(d){return d.y;},
        margin : { top: 10, right: 10, bottom: 10, left: 10 },
        showLegend: true,
        showControls:true,
        donut: true,
        growOnHover: true,
        duration: 3000,
        donutRatio: 0.3
      }
    }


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

      this.donutChartDataInscritos = [
        { key: 'Madres ', y : 784466, 'color': '#49b6d6'},
        { key: 'Menores ', y : 416747, 'color': '#348fe2'}
      ];

      this.donutChartDataActivacionPago = [
        { key: 'Total Activado', y : 784466, 'color': '#00acac'},
        { key: 'Total Pagado', y : 416747, 'color': '#32a932'}
      ];

      this.donutChartDataPresupuesto = [
        { key: 'Activado Bs', y : 784466, 'color': '#f59c1a'},
        { key: 'Pagado Bs', y : 416747, 'color': '#ff5b57'}
      ];
      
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