import {Component, OnInit} from '@angular/core';
import {NgbDateStruct} from '@ng-bootstrap/ng-bootstrap';
import {danio, ddia, dfechafin, dfechainicio, dmes, formatdatepicker} from '../../../../config/constantes';
import {LoginService} from '../../login/login.service';
import {ReclamoService} from '../reclamo.service';
import {catchError} from 'rxjs/operators';
import swal from 'sweetalert2';
import {throwError} from 'rxjs';
import {UsuarioService} from '../../usuario/usuario.service';
import {ParametrosReporte} from '../../../../parametros/ParametrosReporte';


@Component({
  selector: 'app-reporte-reclamos',
  templateUrl: './reporte-reclamos.component.html',
  styleUrls: []
})
export class ReporteReclamosComponent implements OnInit {

  tituloPanel: string;
  fechainicio: NgbDateStruct;
  fechafin: NgbDateStruct;
  deshabilitar: boolean;
  cargando: boolean;
  formatdatepicker = formatdatepicker;
  parametrosReporte: ParametrosReporte =  new ParametrosReporte();
  nombreReporte: string;
  reporteUrl: string;
  dptosUsuario: any;

  constructor(
    private loginService: LoginService,
    private reclamoService: ReclamoService,
    private usuarioService: UsuarioService
  ) {
    this.fechainicio = {year: danio, month: 1, day: 1};
    this.fechafin = {year: danio, month: dmes, day: ddia+1};
  }

  ngOnInit() {
    this.tituloPanel = 'Reporte de Reclamos';
    this.deshabilitar = false;
    this.cargando = false;
    this.parametrosReporte.fechaInicio = dfechainicio;
    this.parametrosReporte.fechaFin = dfechafin;
    this.parametrosReporte.departamento = '1';
    this.nombreReporte = 'Reporte de reclamos registrados';
    this.reporteUrl = '';
    this.getAllDepartamentosUsuario();
  }

  getAllDepartamentosUsuario () {
    const { idusuario } = this.loginService.usuario;
    this.usuarioService.getAllDepartamentosUsuario(idusuario).subscribe((data) => {
      this.dptosUsuario = data.departamentos;
    });
  }

  getCargarReporte(tipo: string) {
    this.parametrosReporte.tipo = tipo;
    this.parametrosReporte.usuario = this.loginService.usuario.usuario;
    this.cargando = true;
    if (tipo === 'pdf') {
      this.deletehijo();
    } else {

      this.getReporteReclamos();
    }
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteReclamos();
  }

  getReporteReclamos() {
    if (this.parametrosReporte.lugarReclamo === 'ENTIDAD BANCARIA') {
      this.reclamoService.getReporteReclamoBancaria(this.parametrosReporte).pipe(
        catchError(e => {
          swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
          this.cargando = false;
          return throwError(e);
        })
      ).subscribe(data => {
        const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
        this.reporteUrl = window.URL.createObjectURL(file);
        this.cargando = false;
        this.visualizarReporte();
      });
    } else { // Reporte Sedem
      this.reclamoService.getReporteReclamoSedem(this.parametrosReporte).pipe(
        catchError(e => {
          swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
          this.cargando = false;
          return throwError(e);
        })
      ).subscribe(data => {
        const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
        this.reporteUrl = window.URL.createObjectURL(file);
        this.cargando = false;
        this.visualizarReporte();
      });
    }
  }

  // reporte excel crudo
  getCargarReporteExcel(tipo: string) {
    this.cargando = true;
    this.parametrosReporte.tipo = tipo;
    if (this.parametrosReporte.lugarReclamo === 'ENTIDAD BANCARIA') {
      this.reclamoService.getReporteReclamoBancariaExcel(this.parametrosReporte).pipe(
        catchError(e => {
          swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
          this.cargando = false;
          return throwError(e);
        })
      ).subscribe(data => {
        const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
        this.reporteUrl = window.URL.createObjectURL(file);
        this.cargando = false;
        this.visualizarReporte();
      });
    } else { // Reporte Sedem
      this.reclamoService.getReporteReclamoSedemExcel(this.parametrosReporte).pipe(
        catchError(e => {
          swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
          this.cargando = false;
          return throwError(e);
        })
      ).subscribe(data => {
        const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
        this.reporteUrl = window.URL.createObjectURL(file);
        this.cargando = false;
        this.visualizarReporte();
      });
    }
  }

  visualizarReporte() {
    if (this.parametrosReporte.tipo === 'pdf') {

      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizador').appendChild(reporte);
    }

    if (this.parametrosReporte.tipo === 'xlsx') {
      const reporte = document.createElement('a');
      reporte.setAttribute('style', 'display:none;');
      document.body.appendChild(reporte);
      reporte.href = this.reporteUrl;
      reporte.download = this.nombreReporte + '.' + this.parametrosReporte.tipo;
      reporte.click();
    }

  }
}
