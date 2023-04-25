import { calcPossibleSecurityContexts } from '@angular/compiler/src/template_parser/binding_parser';
import { Component, OnInit, ViewEncapsulation } from '@angular/core';
import { DomSanitizer, SafeUrl } from '@angular/platform-browser';
import { Router } from '@angular/router';
import { donutChartOptions, stackedCharOptionsMultiBarChartCantidad, stackedChartOptionsAreaChartCantidad, stackedChartOptionsAreaChartMonto, stackedChartOptionsMultiBarChartMonto } from '../../../../config/configuracionChars';
import { dfechafin, dfechafinActual, dfechainicio, nombremes } from '../../../../config/constantes';
import { ActivacionPagosDTO } from '../../../../entities/activacionPagosDTO';
import { ActivacionPagosDTOMes } from '../../../../entities/activacionPagosDTOMes';
import { ActivacionPagosMontosDTO } from '../../../../entities/activacionPagosMontosDTO';
import { Departamento } from '../../../../entities/departamento';
import { MadresMenoresInscDTO } from '../../../../entities/madresMenoresInscDTO';
import { PresupuestoActivacion } from '../../../../entities/presupuestoActivacion';
import { Usuario } from '../../../../entities/usuario';
import { LoginService } from '../../login/login.service';
import { DepartamentoService } from '../../services/departamento/departamento.service';
import { PresupuestoActivacionService } from '../../services/presupuestoActivacion/presupuestoActivacion.service';
import { UsuarioService } from '../../usuario/usuario.service';
import { TableroControlService } from '.././tableroControl.service';

declare let d3: any;
@Component({
  selector: 'app-tableroControl',
  templateUrl: './tableroControl.component.html',
  // include original styles
  styleUrls: [
    '../../../../../../node_modules/nvd3/build/nv.d3.css'
  ],
  encapsulation: ViewEncapsulation.None
})
export class TableroControlComponent implements OnInit {

  total:number;
  dActivacions :ActivacionPagosDTOMes[];
  dActivacion :ActivacionPagosDTOMes;
  dPagos :ActivacionPagosDTO[];
  dPago :ActivacionPagosDTO; 
  dmadresMenoresInsc :  MadresMenoresInscDTO[];
  dactivacionPagos : ActivacionPagosMontosDTO[];
  
  dpresupuesto : number;
  dmontoActivado : number;
  dmontoPagado : number;
  dporcentajeActivadoPresupuesto;  
  dporcentajePagadoPresupuesto;  
  dmontoPorCobrar : number;
  dporcentajemontoPorCobrar;
  dporcentajeAvance;

  dtotalinscritos : number;
  dmadresInscritas : number;
  dporcentajeMadresInscritas;
  dmenoresInscritos : number;
  dporcentajemenoresInscritos;

  dActivacionMonto :number;
  dActivacionCantidad : number;
  dPagosMonto :number;
  dPagosCantidad : number;

  url: String = "localhost:4206";

  fechaInicio = dfechainicio; 
  fechaFin = dfechafin;
  fechaFinActual = dfechafinActual;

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

  /*filtros dashboard*/
  ddepartamentos = [];
  departamento: string;
  //carga: boolean = true;
  dpreupuestoActivacion: PresupuestoActivacion;

  /*Usuario*/
  dusuario: Usuario = new Usuario();
  ddepartamentoUsuario;

  constructor(private loginService: LoginService,private router: Router,private tableroControlService: TableroControlService, private sanitizer:DomSanitizer,
    private presupuestoActivacionService: PresupuestoActivacionService,private usuarioService: UsuarioService) { 
  }

  ngOnInit() {
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
    this.getDepartamentosUsuario(this.dusuario);
    this.initializeChart();
  }
 
  //graficos chart
  initializeChart(){
    //chars 
    this.stackedChartOptionsPagosMonto = stackedChartOptionsAreaChartMonto;

    this.stackedChartOptionsPagosCantidad = stackedChartOptionsAreaChartCantidad;

    this.stackedChartOptionsActivacionMonto = stackedChartOptionsMultiBarChartMonto;

    this.stackedCharOptionsActivacionCantidad = stackedCharOptionsMultiBarChartCantidad;

    this.donutChartOptions = donutChartOptions;
  }

  getDepartamentosUsuario(dusuario) {
    this.usuarioService.getAllDepartamentosUsuario(dusuario.idusuario)
    .subscribe((response) => {
      this.ddepartamentos = response.departamentos;
      this.ddepartamentoUsuario = response.departamento;

      let iddepto = '0';

      if(this.ddepartamentos.length == 1 || (this.ddepartamentos.length > 1 && this.ddepartamentos.length < 9)){
        iddepto = this.ddepartamentoUsuario.codigo;

        this.departamento = iddepto;
      }

      this.getpagosSintesis(iddepto);
      this.getacivacionSintesisxMes(iddepto);
      this.getactivacionPagosMontos(iddepto);
      this.getmadresMenoresInscritos(iddepto);
      this.getAllPresupuestoActivacion(iddepto);

    });
  }

  getFiltroDepto(depto){

    //this.carga = true;
    if(depto === undefined || depto === "undefined"){
      depto = '0';
    }

    this.getpagosSintesis(depto); 
    this.getacivacionSintesisxMes(depto); 
    this.getactivacionPagosMontos(depto); 
    this.getmadresMenoresInscritos(depto);
    this.getAllPresupuestoActivacion(depto);
  }

  getAllPresupuestoActivacion(depto){
    this.dpresupuesto = 0;

    this.presupuestoActivacionService.getAllPresupuestoActivacion(depto).subscribe((response) => {
      this.dpreupuestoActivacion = response;
      this.dpresupuesto = this.dpreupuestoActivacion.presupuesto;
    });
  }

  getpagosSintesis(depto){
    this.dPagos = [];
    this.dPagosMonto = 0;
    this.dPagosCantidad = 0;

    this.tableroControlService.getpagosSintesis(this.fechaInicio,this.fechaFinActual,depto).subscribe((response) => {
      this.dPagos = response;

      this.stackedChartDataPagosMonto = [];
      let cis_M=[], cpn_M=[], cpp_M=[];
      this.stackedChartDataPagosCantidad = [];
      let cis_C=[], cpn_C=[], cpp_C=[];
      this.dPagosMonto = 0;
      this.dPagosCantidad = 0;

      for(const i of this.dPagos){
        cis_M.push([i.fecha,i.cis_M]);
        cpn_M.push([i.fecha,i.cpn_M]);
        cpp_M.push([i.fecha,i.cpp_M]);
        this.dPagosMonto = i.monto + this.dPagosMonto;

        cis_C.push([i.fecha,i.cis_C]);
        cpn_C.push([i.fecha,i.cpn_C]);
        cpp_C.push([i.fecha,i.cpp_C]);
        this.dPagosCantidad = i.cantidad + this.dPagosCantidad;
      }

      this.stackedChartDataPagosMonto.push({"key":"CIS" ,"color":"#5AC8FA","values":cis_M},
      {"key":"CPN","color": "#348fe2","values":cpn_M},
      {"key":"CPP","color": "#00ACAC","values":cpp_M});

      this.stackedChartDataPagosCantidad.push({"key":"CIS" ,"color":"#5AC8FA","values":cis_C},
      {"key":"CPN","color": "#348fe2","values":cpn_C},
      {"key":"CPP","color": "#00ACAC","values":cpp_C});
    });
  }

  getacivacionSintesisxMes(depto){
    this.dActivacions = [];
    this.dActivacionMonto = 0;
    this.dActivacionCantidad = 0;

    this.tableroControlService.getacivacionSintesisxMes(this.fechaInicio,this.fechaFinActual,depto).subscribe((response) => {
     
      this.dActivacions = response;

      this.stackedChartDataActivacionMonto = [];
      let cis_M=[], cpn_M=[], cpp_M=[];
      this.stackedChartDataActivacionCantidad = [];
      let cis_C=[], cpn_C=[], cpp_C=[];
      this.dActivacionMonto = 0;
      this.dActivacionCantidad = 0;

      for(const i of this.dActivacions){
        cis_M.push({"label": i.mes,"value": i.cis_M});
        cpn_M.push({"label": i.mes,"value": i.cpn_M});
        cpp_M.push({"label": i.mes,"value": i.cpp_M});
        this.dActivacionMonto = i.monto + this.dActivacionMonto;

        cis_C.push({"label": i.mes,"value": i.cis_C});
        cpn_C.push({"label": i.mes,"value": i.cpn_C});
        cpp_C.push({"label": i.mes,"value": i.cpp_C});
        this.dActivacionCantidad = i.cantidad + this.dActivacionCantidad;
      }

      this.stackedChartDataActivacionMonto.push({"key":"CIS" ,"color":"#5AC8FA","values":cis_M},
      {"key":"CPN","color": "#348fe2","values":cpn_M},
      {"key":"CPP","color": "#00ACAC","values":cpp_M});

      this.stackedChartDataActivacionCantidad.push({"key":"CIS" ,"color":"#5AC8FA","values":cis_C},
      {"key":"CPN","color": "#348fe2","values":cpn_C},
      {"key":"CPP","color": "#00ACAC","values":cpp_C});
       
    });
  }

  getactivacionPagosMontos(depto){
    this.dactivacionPagos = [];
    this.dmontoActivado = 0;
    this.dmontoPagado = 0;
    this.dporcentajeActivadoPresupuesto = 0;
    this.dporcentajePagadoPresupuesto = 0;
    this.dmontoPorCobrar = 0;
    this.dporcentajemontoPorCobrar = 0;
    this.dporcentajeAvance = 0;

    this.tableroControlService.getactivacionPagosMontos(this.fechaInicio,this.fechaFinActual,depto).subscribe((response) => {
      this.dactivacionPagos = response;

      this.dmontoActivado = this.dactivacionPagos[0].totalActivado ;
      this.dmontoPagado = this.dactivacionPagos[0].totalPagado;
      this.dporcentajeActivadoPresupuesto = ((this.dmontoActivado / this.dpresupuesto) * 100).toFixed(2); 
      this.dporcentajePagadoPresupuesto = ((this.dmontoPagado / this.dpresupuesto) * 100).toFixed(2);  
      let dporcentajePresuouestoFaltante = (100 - this.dporcentajePagadoPresupuesto).toFixed(2); 

      this.dmontoPorCobrar = (this.dmontoActivado - this.dmontoPagado) - this.dactivacionPagos[0].montoRevertido;  
      this.dporcentajemontoPorCobrar = ((this.dmontoPorCobrar / this.dmontoActivado) * 100).toFixed(2);  
      this.dporcentajeAvance = ((this.dmontoPagado / this.dmontoActivado) * 100).toFixed(2);  

      this.donutChartDataActivacionPago = [
        { key: 'Total Pagado', y : this.dactivacionPagos[0].totalPagado, 'color': '#00acac'},
        { key: 'Monto por Cobrar', y : this.dmontoPorCobrar, 'color': '#32a932'}
      ];
      
      this.donutChartDataPresupuesto = [
        { key: 'Ejecutado ' + this.dporcentajePagadoPresupuesto + ' %', y : this.dactivacionPagos[0].totalPagado, 'color': '#f59c1a'},
        { key: 'Por Ejecutar ' + dporcentajePresuouestoFaltante +  ' %', y : (this.dpresupuesto - this.dactivacionPagos[0].totalPagado), 'color': '#ff5b57'}
      ];

   /*   { key: 'Ejecutado ' + this.dactivacionPagos[0].totalPagado + 'Bs', y : this.dporcentajePagadoPresupuesto, 'color': '#f59c1a', porcentaje:this.dporcentajePagadoPresupuesto},
      { key: 'Por Ejecutar ' + this.dpresupuesto +  ' Bs' , y : dporcentajePresuouestoFaltante, 'color': '#ff5b57', porcentaje:dporcentajePresuouestoFaltante}*/

      //this.carga = false;
    });
  } 

  getmadresMenoresInscritos(depto){
    this.dmadresMenoresInsc = [];
    this.dtotalinscritos = 0;
    this.dmadresInscritas = 0;
    this.dporcentajeMadresInscritas = 0;
    this.dmenoresInscritos = 0;
    this.dporcentajemenoresInscritos = 0;

    this.tableroControlService.getmadresMenoresInscritos(this.fechaInicio,this.fechaFinActual,depto).subscribe((response) => {
      this.dmadresMenoresInsc = response;

      this.donutChartDataInscritos = [
        { key: 'Madres ', y : this.dmadresMenoresInsc[0].madresinscritas, 'color': '#49b6d6'},
        { key: 'Menores ', y : this.dmadresMenoresInsc[0].menoresinscritos, 'color': '#348fe2'}
      ];

      this.dtotalinscritos = this.dmadresMenoresInsc[0].madresinscritas + this.dmadresMenoresInsc[0].menoresinscritos;
      this.dmadresInscritas = this.dmadresMenoresInsc[0].madresinscritas;
      this.dporcentajeMadresInscritas = ((this.dmadresInscritas  / this.dtotalinscritos) * 100).toFixed(2);
      this.dmenoresInscritos = this.dmadresMenoresInsc[0].menoresinscritos;
      this.dporcentajemenoresInscritos = ((this.dmenoresInscritos  / this.dtotalinscritos) * 100).toFixed(2);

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
