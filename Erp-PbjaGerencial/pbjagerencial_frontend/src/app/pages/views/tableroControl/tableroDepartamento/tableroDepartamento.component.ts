import { ActivacionService } from './../../activacion/activacion.service';
import { environment } from './../../../../../environments/environment';
import { PresupuestoActivacion } from './../../../../entities/presupuestoActivacion';
import { Component, OnInit, ViewEncapsulation } from '@angular/core';
import { DomSanitizer } from '@angular/platform-browser';
import { Router } from '@angular/router';
import { donutChartOptions } from '../../../../config/configuracionChars';
import { dfechafin, dfechafinActual, dfechainicio } from '../../../../config/constantes';
import { Usuario } from '../../../../entities/usuario';
import { LoginService } from '../../login/login.service';
import { PresupuestoActivacionService } from '../../services/presupuestoActivacion/presupuestoActivacion.service';
import { UsuarioService } from '../../usuario/usuario.service';
import { TableroControlService } from '.././tableroControl.service';
import { GestionDeptosActivados } from './../../../../entities/gestionDeptosActivados';
import swal from "sweetalert2";
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';
import { TableroDepartamentoService } from './tableroDepartamento.service';
import { TempInaguracion } from './../../../../entities/tempInaguracion';
import { timer } from 'rxjs';
import { GestionActivacionDTO } from './../../../../entities/gestionActivacionDTO';

@Component({
  selector: 'app-tableroDepartamento',
  templateUrl: './tableroDepartamento.component.html',
    // include original styles
    styleUrls: [
      '../../../../../../node_modules/nvd3/build/nv.d3.css',
      './tablero-departamento.componet.css'
    ],
    encapsulation: ViewEncapsulation.None
})
export class TableroDepartamentoComponent implements OnInit {

  total:number;
  dactivacionPagosDeptos : GestionDeptosActivados[];
  dtempInaguracions : TempInaguracion[];
  dtempInaguracion : TempInaguracion = new TempInaguracion();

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
  dgestions: GestionActivacionDTO[];
  mostrar: boolean = false;
  mostrarDatos: boolean = false;
  anio = new Date().getFullYear();

  /*Usuario*/
  dusuario: Usuario = new Usuario();
  ddepartamentoUsuario;

  modalOptions: NgbModalOptions;
  titulo: string;
  contardorServicio: number = 10;
  verInterval: Boolean = false;
  verBotones: Boolean = true;
  recurso = environment.recurso;

  /*presupuesto*/
  dpresupuesto : number;
  dmontoActivado : number;
  dmontoPagado : number;
  dpreupuestoActivacion: PresupuestoActivacion;

  constructor(
    private loginService: LoginService,
    private router: Router,
    private tableroControlService: TableroControlService,
    private sanitizer:DomSanitizer,
    private presupuestoActivacionService: PresupuestoActivacionService,
    private usuarioService: UsuarioService,
    private ngModal: NgbModal,
    private tableroDepartamentoService: TableroDepartamentoService,
    private activacionService: ActivacionService,
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg'
    };
  }

  ngOnInit() {
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
    this.getGestionActivacion();
    this.getTempInaguracionActivos(this.anio);
    this.initializeChart();
  }

  getGestionActivacion() { 
    this.activacionService.getGestionActivacion()
    .subscribe((response) => {
      this.dgestions = response;
    });
  }

  //graficos chart
  initializeChart(){
    //chars
    this.donutChartOptions = donutChartOptions;
  }

  getTempInaguracionActivos(gestion){
    this.tableroDepartamentoService.getTempInaguracionActivos(gestion).subscribe((response) => {
      this.dtempInaguracions = response;
      if(this.dtempInaguracions.length == 0){
        this.mostrar = true;
      }else{
        this.mostrarDatos = true;
        this.getIntervalo();
        this.getAllPresupuestoActivacionGestion('0');
      }
    });
  }

  getFiltroGestion(gestion){
    this.anio = gestion;
    this.getIntervalo();
    this.getAllPresupuestoActivacionGestion('0');

  }

  iniciarProceso() {
      swal
      .fire({
        title: "Iniciar Pagos BJA?",
        text: "¡Se comnezara con el cargado ...!",
        icon: "info",
        showCancelButton: true,
        confirmButtonColor: "#00acac",
        cancelButtonColor: "#d33",
        confirmButtonText: "Si, adelante!",
      })
      .then((result) => {
        if (result.value) {
          this.getConectandoServicios();
        }
      });
    }

    getConectandoServicios(){

      this.verBotones = false;
      this.verInterval = true;

      var id = setInterval(() => {
        this.contardorServicio = Number(this.contardorServicio) + Number(10);
        if(this.contardorServicio==100) {
          clearInterval(id);
          this.verInterval = false;

          this.dtempInaguracion = new TempInaguracion();
          this.dtempInaguracion.gestion = this.anio.toString();
          this.dtempInaguracion.estado = true;

          this.tableroDepartamentoService.createTempInaguracion(this.dtempInaguracion).subscribe((response) => {
            this.dtempInaguracion = response.tempInaguracion;
            this.mostrarDatos = true;
            this.ngModal.dismissAll();
            this.mostrar = false;
            this.getIntervalo();
            this.getAllPresupuestoActivacionGestion('0');
          });
        }
      }, 1000);

    }

    getAllPresupuestoActivacionGestion(depto){
      this.dpresupuesto = 0;
      timer(5000).subscribe(x => {
        this.presupuestoActivacionService.getAllPresupuestoActivacionGestion(depto,this.anio.toString()).subscribe((response) => {
          this.dpreupuestoActivacion = response;
          this.dpresupuesto = this.dpreupuestoActivacion.presupuesto;
        });
      });
    }

    getIntervalo(){
    timer(5000, 3600000).subscribe(x => {
        this.getactivacionPagosMontos();
      });
    }

    getactivacionPagosMontos(){

      this.dmontoActivado = 0;
      this.dmontoPagado = 0;
      this.dmontoActivado_Chuquisaca = 0;
      this.dmontoPagado_Chuquisaca = 0;
      this.dmontoPorCobrar_Chuquisaca = 0;
      this.dporcentajemontoPorCobrar_Chuquisaca = 0;
      this.dporcentajeAvance_Chuquisaca = 0;

      this.dmontoActivado_Lapaz = 0;
      this.dmontoPagado_Lapaz = 0;
      this.dmontoPorCobrar_Lapaz = 0;
      this.dporcentajemontoPorCobrar_Lapaz = 0;
      this.dporcentajeAvance_Lapaz = 0;

      this.dmontoActivado_Cochabamba = 0;
      this.dmontoPagado_Cochabamba = 0;
      this.dmontoPorCobrar_Cochabamba = 0;
      this.dporcentajemontoPorCobrar_Cochabamba = 0;
      this.dporcentajeAvance_Cochabamba = 0;

      this.dmontoActivado_Oruro = 0;
      this.dmontoPagado_Oruro = 0;
      this.dmontoPorCobrar_Oruro = 0;
      this.dporcentajemontoPorCobrar_Oruro = 0;
      this.dporcentajeAvance_Oruro = 0;

      this.dmontoActivado_Potosi = 0;
      this.dmontoPagado_Potosi = 0;
      this.dmontoPorCobrar_Potosi = 0;
      this.dporcentajemontoPorCobrar_Potosi = 0;
      this.dporcentajeAvance_Potosi = 0;

      this.dmontoActivado_Tarija = 0;
      this.dmontoPagado_Tarija = 0;
      this.dmontoPorCobrar_Tarija = 0;
      this.dporcentajemontoPorCobrar_Tarija = 0;
      this.dporcentajeAvance_Tarija = 0;

      this.dmontoActivado_SantaCruz = 0;
      this.dmontoPagado_SantaCruz = 0;
      this.dmontoPorCobrar_SantaCruz = 0;
      this.dporcentajemontoPorCobrar_SantaCruz = 0;
      this.dporcentajeAvance_SantaCruz = 0;

      this.dmontoActivado_Beni = 0;
      this.dmontoPagado_Beni = 0;
      this.dmontoPorCobrar_Beni = 0;
      this.dporcentajemontoPorCobrar_Beni = 0;
      this.dporcentajeAvance_Beni = 0;

      this.dmontoActivado_Pando = 0;
      this.dmontoPagado_Pando = 0;
      this.dmontoPorCobrar_Pando = 0;
      this.dporcentajemontoPorCobrar_Pando = 0;
      this.dporcentajeAvance_Pando = 0;

      this.tableroControlService.getpresupuestoActivacionDeptos(this.anio).subscribe((response) => {

        this.dactivacionPagosDeptos = response;
        this.dmontoActivado = 0;
        this.dmontoPagado = 0;

        for(let depto of this.dactivacionPagosDeptos){
          this.dmontoActivado = this.dmontoActivado + depto.activado;
          this.dmontoPagado = this.dmontoPagado + depto.cobrado;

        switch (depto.departamento) {
          case 'CHUQUISACA':
            this.dmontoActivado_Chuquisaca = depto.activado ;
            this.dmontoPagado_Chuquisaca = depto.cobrado;
            this.dmontoPorCobrar_Chuquisaca = depto.porCobrar;
            this.dporcentajemontoPorCobrar_Chuquisaca = depto.porcentajePorCobrar;
            this.dporcentajeAvance_Chuquisaca = depto.porcentaje;

            this.donutChartDataActivacionPago_Chuquisaca = [
              { key: 'Total Pagado', y : depto.cobrado, 'color': '#ff5b59'},
              { key: 'Monto por Cobrar', y : depto.porCobrar, 'color': '#fc6f9c'}
            ];
          break;
          case 'LA PAZ':
            this.dmontoActivado_Lapaz = depto.activado;
            this.dmontoPagado_Lapaz = depto.cobrado;
            this.dmontoPorCobrar_Lapaz = depto.porCobrar;
            this.dporcentajemontoPorCobrar_Lapaz = depto.porcentajePorCobrar;
            this.dporcentajeAvance_Lapaz = depto.porcentaje;

            this.donutChartDataActivacionPago_Lapaz = [
              { key: 'Total Pagado', y : depto.cobrado, 'color': '#00acac'},
              { key: 'Monto por Cobrar', y : depto.porCobrar, 'color': '#32a932'}
            ];
          break;
          case 'COCHABAMBA':
            this.dmontoActivado_Cochabamba = depto.activado ;
            this.dmontoPagado_Cochabamba = depto.cobrado;
            this.dmontoPorCobrar_Cochabamba = depto.porCobrar;
            this.dporcentajemontoPorCobrar_Cochabamba = depto.porcentajePorCobrar;
            this.dporcentajeAvance_Cochabamba = depto.porcentaje;

            this.donutChartDataActivacionPago_Cochabamba = [
              { key: 'Total Pagado', y : depto.cobrado, 'color': '#3592e0'},
              { key: 'Monto por Cobrar', y : depto.porCobrar, 'color': '#62bcdd'}
            ];
          break;
          case 'ORURO':
            this.dmontoActivado_Oruro = depto.activado ;
            this.dmontoPagado_Oruro = depto.cobrado;
            this.dmontoPorCobrar_Oruro = depto.porCobrar;
            this.dporcentajemontoPorCobrar_Oruro = depto.porcentajePorCobrar;
            this.dporcentajeAvance_Oruro = depto.porcentaje;

            this.donutChartDataActivacionPago_Oruro = [
              { key: 'Total Pagado', y : depto.cobrado, 'color': '#ff8683'},
              { key: 'Monto por Cobrar', y : depto.porCobrar, 'color': '#ff433f'}
            ];
          break;
          case 'POTOSI':
            this.dmontoActivado_Potosi = depto.activado ;
            this.dmontoPagado_Potosi = depto.cobrado;
            this.dmontoPorCobrar_Potosi = depto.porCobrar;
            this.dporcentajemontoPorCobrar_Potosi = depto.porcentajePorCobrar;
            this.dporcentajeAvance_Potosi = depto.porcentaje;

            this.donutChartDataActivacionPago_Potosi = [
              { key: 'Total Pagado', y : depto.cobrado, 'color': '#f59a1b'},
              { key: 'Monto por Cobrar', y : depto.porCobrar, 'color': '#fe5c55'}
            ];
          break;
          case 'TARIJA':
            this.dmontoActivado_Tarija = depto.activado ;
            this.dmontoPagado_Tarija = depto.cobrado;
            this.dmontoPorCobrar_Tarija = depto.porCobrar;
            this.dporcentajemontoPorCobrar_Tarija = depto.porcentajePorCobrar;
            this.dporcentajeAvance_Tarija = depto.porcentaje;

            this.donutChartDataActivacionPago_Tarija = [
              { key: 'Total Pagado', y : depto.cobrado, 'color': '#fe5c55'},
              { key: 'Monto por Cobrar', y : depto.porCobrar, 'color': '#f59a1b'}
            ];
          break;
          case 'SANTA CRUZ':
            this.dmontoActivado_SantaCruz = depto.activado ;
            this.dmontoPagado_SantaCruz = depto.cobrado;
            this.dmontoPorCobrar_SantaCruz = depto.porCobrar;
            this.dporcentajemontoPorCobrar_SantaCruz = depto.porcentajePorCobrar;
            this.dporcentajeAvance_SantaCruz = depto.porcentaje;

            this.donutChartDataActivacionPago_SantaCruz = [
              { key: 'Total Pagado', y : depto.cobrado, 'color': '#30a936'},
              { key: 'Monto por Cobrar', y : depto.porCobrar, 'color': '#01aba8'}
            ];
          break;
          case 'BENI':
            this.dmontoActivado_Beni = depto.activado ;
            this.dmontoPagado_Beni = depto.cobrado;
            this.dmontoPorCobrar_Beni = depto.porCobrar;
            this.dporcentajemontoPorCobrar_Beni = depto.porcentajePorCobrar;
            this.dporcentajeAvance_Beni = depto.porcentaje;

            this.donutChartDataActivacionPago_Beni = [
              { key: 'Total Pagado', y : depto.cobrado, 'color': '#45c645'},
              { key: 'Monto por Cobrar', y : depto.porCobrar, 'color': '#2c952c'}
            ];
          break;
          case 'PANDO':
            this.dmontoActivado_Pando = depto.activado ;
            this.dmontoPagado_Pando = depto.cobrado;
            this.dmontoPorCobrar_Pando = depto.porCobrar;
            this.dporcentajemontoPorCobrar_Pando =  depto.porcentajePorCobrar;
            this.dporcentajeAvance_Pando = depto.porcentaje;

            this.donutChartDataActivacionPago_Pando = [
              { key: 'Total Pagado', y : depto.cobrado, 'color': '#36aa30'},
              { key: 'Monto por Cobrar', y : depto.porCobrar, 'color': '#fbd801'}
            ];
          break;

        }
      }

      })

    };

  activarInaguracion(mActivar) {
    this.titulo = 'INICIO DE PAGO';
    this.ngModal.open(mActivar, this.modalOptions);
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
