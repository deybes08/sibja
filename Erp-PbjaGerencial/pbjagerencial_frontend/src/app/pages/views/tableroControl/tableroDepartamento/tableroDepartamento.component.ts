import { calcPossibleSecurityContexts } from '@angular/compiler/src/template_parser/binding_parser';
import { Component, OnInit, ViewEncapsulation } from '@angular/core';
import { DomSanitizer, SafeUrl } from '@angular/platform-browser';
import { Router } from '@angular/router';
import { donutChartOptions } from '../../../../config/configuracionChars';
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

@Component({
  selector: 'app-tableroDepartamento',
  templateUrl: './tableroDepartamento.component.html',
    // include original styles
    styleUrls: [
      '../../../../../../node_modules/nvd3/build/nv.d3.css'
    ],
    encapsulation: ViewEncapsulation.None 
})
export class TableroDepartamentoComponent implements OnInit {

  total:number;
  dActivacions :ActivacionPagosDTOMes[];
  dActivacion :ActivacionPagosDTOMes;
  dPagos :ActivacionPagosDTO[];
  dPago :ActivacionPagosDTO; 
  dmadresMenoresInsc :  MadresMenoresInscDTO[];
  dactivacionPagos : ActivacionPagosMontosDTO[];

  //deptos

  dmontoPorCobrar_Chuquisaca : number;  
  dporcentajemontoPorCobrar_Chuquisaca;
  dmontoActivado_Chuquisaca : number;
  dmontoPagado_Chuquisaca : number;
  dporcentajeAvance_Chuquisaca;

  dmontoPorCobrar_Lapaz : number;  
  dporcentajemontoPorCobrar_Lapaz;
  dmontoActivado_Lapaz : number;
  dmontoPagado_Lapaz : number;
  dporcentajeAvance_Lapaz;

  dmontoPorCobrar_Cochabamba : number;  
  dporcentajemontoPorCobrar_Cochabamba;
  dmontoActivado_Cochabamba : number;
  dmontoPagado_Cochabamba : number;
  dporcentajeAvance_Cochabamba;

  dmontoPorCobrar_Oruro : number;  
  dporcentajemontoPorCobrar_Oruro;
  dmontoActivado_Oruro : number;
  dmontoPagado_Oruro : number;
  dporcentajeAvance_Oruro;

  dmontoPorCobrar_Potosi : number;  
  dporcentajemontoPorCobrar_Potosi;
  dmontoActivado_Potosi : number;
  dmontoPagado_Potosi : number;
  dporcentajeAvance_Potosi;

  dmontoPorCobrar_Tarija : number;  
  dporcentajemontoPorCobrar_Tarija;
  dmontoActivado_Tarija : number;
  dmontoPagado_Tarija : number;
  dporcentajeAvance_Tarija;

  dmontoPorCobrar_SantaCruz : number;  
  dporcentajemontoPorCobrar_SantaCruz;
  dmontoActivado_SantaCruz : number;
  dmontoPagado_SantaCruz : number;
  dporcentajeAvance_SantaCruz;

  dmontoPorCobrar_Beni : number;  
  dporcentajemontoPorCobrar_Beni;
  dmontoActivado_Beni : number;
  dmontoPagado_Beni : number;
  dporcentajeAvance_Beni;

  dmontoPorCobrar_Pando : number;  
  dporcentajemontoPorCobrar_Pando;
  dmontoActivado_Pando : number;
  dmontoPagado_Pando : number;
  dporcentajeAvance_Pando;


  fechaInicio = dfechainicio; 
  fechaFin = dfechafin;
  fechaFinActual = dfechafinActual;

  //chars
  donutChartOptions;
  donutChartDataActivacionPago_Chuquisaca;
  donutChartDataActivacionPago_Lapaz;
  donutChartDataActivacionPago_Cochabamba;
  donutChartDataActivacionPago_Oruro;
  donutChartDataActivacionPago_Potosi;
  donutChartDataActivacionPago_Tarija;
  donutChartDataActivacionPago_SantaCruz;
  donutChartDataActivacionPago_Beni;
  donutChartDataActivacionPago_Pando;


  /*filtros dashboard*/
  ddepartamentos = [];
  departamento: string;
  //carga: boolean = true;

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
  
        for (let depto of this.ddepartamentos){
          console.log(depto.codigo)
          this.getactivacionPagosMontos(depto.codigo);
        }

      });
    }

    getactivacionPagosMontos(depto){
      
      this.tableroControlService.getactivacionPagosMontos(this.fechaInicio,this.fechaFinActual,depto).subscribe((response) => {
        this.dactivacionPagos = response;

        switch (depto) {
          case '01':
            this.dmontoActivado_Chuquisaca = this.dactivacionPagos[0].totalActivado ;
            this.dmontoPagado_Chuquisaca = this.dactivacionPagos[0].totalPagado;  
            this.dmontoPorCobrar_Chuquisaca = (this.dmontoActivado_Chuquisaca - this.dmontoPagado_Chuquisaca) - this.dactivacionPagos[0].montoRevertido;  
            this.dporcentajemontoPorCobrar_Chuquisaca = ((this.dmontoPorCobrar_Chuquisaca / this.dmontoActivado_Chuquisaca) * 100).toFixed(2);  
            this.dporcentajeAvance_Chuquisaca = ((this.dmontoPagado_Chuquisaca / this.dmontoActivado_Chuquisaca) * 100).toFixed(2);    
            
            this.donutChartDataActivacionPago_Chuquisaca = [
              { key: 'Total Pagado', y : this.dactivacionPagos[0].totalPagado, 'color': '#00acac'},
              { key: 'Monto por Cobrar', y : this.dmontoPorCobrar_Chuquisaca, 'color': '#32a932'}
            ];  
          break;
          case '02':
            this.dmontoActivado_Lapaz = this.dactivacionPagos[0].totalActivado ;
            this.dmontoPagado_Lapaz = this.dactivacionPagos[0].totalPagado;  
            this.dmontoPorCobrar_Lapaz = (this.dmontoActivado_Lapaz - this.dmontoPagado_Lapaz) - this.dactivacionPagos[0].montoRevertido;  
            this.dporcentajemontoPorCobrar_Lapaz = ((this.dmontoPorCobrar_Lapaz / this.dmontoActivado_Lapaz) * 100).toFixed(2);  
            this.dporcentajeAvance_Lapaz = ((this.dmontoPagado_Lapaz / this.dmontoActivado_Lapaz) * 100).toFixed(2);    
            
            this.donutChartDataActivacionPago_Lapaz = [
              { key: 'Total Pagado', y : this.dactivacionPagos[0].totalPagado, 'color': '#00acac'},
              { key: 'Monto por Cobrar', y : this.dmontoPorCobrar_Lapaz, 'color': '#32a932'}
            ];  
          break;
          case '03':
            this.dmontoActivado_Cochabamba = this.dactivacionPagos[0].totalActivado ;
            this.dmontoPagado_Cochabamba = this.dactivacionPagos[0].totalPagado;  
            this.dmontoPorCobrar_Cochabamba = (this.dmontoActivado_Chuquisaca - this.dmontoPagado_Cochabamba) - this.dactivacionPagos[0].montoRevertido;  
            this.dporcentajemontoPorCobrar_Cochabamba = ((this.dmontoPorCobrar_Chuquisaca / this.dmontoActivado_Cochabamba) * 100).toFixed(2);  
            this.dporcentajeAvance_Cochabamba = ((this.dmontoPagado_Chuquisaca / this.dmontoActivado_Cochabamba) * 100).toFixed(2);    
            
            this.donutChartDataActivacionPago_Cochabamba = [
              { key: 'Total Pagado', y : this.dactivacionPagos[0].totalPagado, 'color': '#00acac'},
              { key: 'Monto por Cobrar', y : this.dmontoPorCobrar_Cochabamba, 'color': '#32a932'}
            ];  
          break;
          case '04':
            this.dmontoActivado_Oruro = this.dactivacionPagos[0].totalActivado ;
            this.dmontoPagado_Oruro = this.dactivacionPagos[0].totalPagado;  
            this.dmontoPorCobrar_Oruro = (this.dmontoActivado_Oruro - this.dmontoPagado_Oruro) - this.dactivacionPagos[0].montoRevertido;  
            this.dporcentajemontoPorCobrar_Oruro = ((this.dmontoPorCobrar_Oruro / this.dmontoActivado_Oruro) * 100).toFixed(2);  
            this.dporcentajeAvance_Oruro = ((this.dmontoPagado_Oruro / this.dmontoActivado_Oruro) * 100).toFixed(2);    
            
            this.donutChartDataActivacionPago_Oruro = [
              { key: 'Total Pagado', y : this.dactivacionPagos[0].totalPagado, 'color': '#00acac'},
              { key: 'Monto por Cobrar', y : this.dmontoPorCobrar_Oruro, 'color': '#32a932'}
            ];  
          break;
          case '05':
            this.dmontoActivado_Potosi = this.dactivacionPagos[0].totalActivado ;
            this.dmontoPagado_Potosi = this.dactivacionPagos[0].totalPagado;  
            this.dmontoPorCobrar_Potosi = (this.dmontoActivado_Potosi - this.dmontoPagado_Potosi) - this.dactivacionPagos[0].montoRevertido;  
            this.dporcentajemontoPorCobrar_Potosi = ((this.dmontoPorCobrar_Potosi / this.dmontoActivado_Potosi) * 100).toFixed(2);  
            this.dporcentajeAvance_Potosi = ((this.dmontoPagado_Potosi / this.dmontoActivado_Potosi) * 100).toFixed(2);    
            
            this.donutChartDataActivacionPago_Potosi = [
              { key: 'Total Pagado', y : this.dactivacionPagos[0].totalPagado, 'color': '#00acac'},
              { key: 'Monto por Cobrar', y : this.dmontoPorCobrar_Potosi, 'color': '#32a932'}
            ];  
          break;
          case '06':
            this.dmontoActivado_Tarija = this.dactivacionPagos[0].totalActivado ;
            this.dmontoPagado_Tarija = this.dactivacionPagos[0].totalPagado;  
            this.dmontoPorCobrar_Tarija = (this.dmontoActivado_Tarija - this.dmontoPagado_Tarija) - this.dactivacionPagos[0].montoRevertido;  
            this.dporcentajemontoPorCobrar_Tarija = ((this.dmontoPorCobrar_Tarija / this.dmontoActivado_Tarija) * 100).toFixed(2);  
            this.dporcentajeAvance_Tarija = ((this.dmontoPagado_Tarija / this.dmontoActivado_Tarija) * 100).toFixed(2);    
            
            this.donutChartDataActivacionPago_Tarija = [
              { key: 'Total Pagado', y : this.dactivacionPagos[0].totalPagado, 'color': '#00acac'},
              { key: 'Monto por Cobrar', y : this.dmontoPorCobrar_Tarija, 'color': '#32a932'}
            ];  
          break;
          case '07':
            this.dmontoActivado_SantaCruz = this.dactivacionPagos[0].totalActivado ;
            this.dmontoPagado_SantaCruz = this.dactivacionPagos[0].totalPagado;  
            this.dmontoPorCobrar_SantaCruz = (this.dmontoActivado_SantaCruz - this.dmontoPagado_SantaCruz) - this.dactivacionPagos[0].montoRevertido;  
            this.dporcentajemontoPorCobrar_SantaCruz = ((this.dmontoPorCobrar_SantaCruz / this.dmontoActivado_SantaCruz) * 100).toFixed(2);  
            this.dporcentajeAvance_SantaCruz = ((this.dmontoPagado_SantaCruz / this.dmontoActivado_SantaCruz) * 100).toFixed(2);    
            
            this.donutChartDataActivacionPago_SantaCruz = [
              { key: 'Total Pagado', y : this.dactivacionPagos[0].totalPagado, 'color': '#00acac'},
              { key: 'Monto por Cobrar', y : this.dmontoPorCobrar_SantaCruz, 'color': '#32a932'}
            ];  
          break;
          case '08':
            this.dmontoActivado_Beni = this.dactivacionPagos[0].totalActivado ;
            this.dmontoPagado_Beni = this.dactivacionPagos[0].totalPagado;  
            this.dmontoPorCobrar_Beni = (this.dmontoActivado_Beni - this.dmontoPagado_Beni) - this.dactivacionPagos[0].montoRevertido;  
            this.dporcentajemontoPorCobrar_Beni = ((this.dmontoPorCobrar_Beni / this.dmontoActivado_Beni) * 100).toFixed(2);  
            this.dporcentajeAvance_Beni = ((this.dmontoPagado_Beni / this.dmontoActivado_Beni) * 100).toFixed(2);    
            
            this.donutChartDataActivacionPago_Beni = [
              { key: 'Total Pagado', y : this.dactivacionPagos[0].totalPagado, 'color': '#00acac'},
              { key: 'Monto por Cobrar', y : this.dmontoPorCobrar_Beni, 'color': '#32a932'}
            ];  
          break;
          case '09':
            this.dmontoActivado_Pando = this.dactivacionPagos[0].totalActivado ;
            this.dmontoPagado_Pando = this.dactivacionPagos[0].totalPagado;  
            this.dmontoPorCobrar_Pando = (this.dmontoActivado_Pando - this.dmontoPagado_Pando) - this.dactivacionPagos[0].montoRevertido;  
            this.dporcentajemontoPorCobrar_Pando = ((this.dmontoPorCobrar_Pando / this.dmontoActivado_Pando) * 100).toFixed(2);  
            this.dporcentajeAvance_Pando = ((this.dmontoPagado_Pando / this.dmontoActivado_Pando) * 100).toFixed(2);    
            
            this.donutChartDataActivacionPago_Pando = [
              { key: 'Total Pagado', y : this.dactivacionPagos[0].totalPagado, 'color': '#00acac'},
              { key: 'Monto por Cobrar', y : this.dmontoPorCobrar_Pando, 'color': '#32a932'}
            ];  
          break;
        
  
        }
        
      });
    } 

}
