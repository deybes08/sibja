import {Component, OnInit} from '@angular/core';
import {NgbDateStruct} from '@ng-bootstrap/ng-bootstrap';
import {LoginService} from '../../login/login.service';
import {ReportePersonalService} from '../reporte-personal.service';
import {catchError} from 'rxjs/operators';
import swal from 'sweetalert2';
import {throwError} from 'rxjs';
import {UsuarioService} from '../../usuario/usuario.service';
import {ParametrosReporte} from '../../../../parametros/ParametrosReporte';

@Component({
  selector: 'app-reporte-personal-medico',
  templateUrl: './reporte-personal-medico.component.html',
  styles: []
})
export class ReportePersonalMedicoComponent implements OnInit {
 
  tituloPanel: string;
  fechainicio: NgbDateStruct;
  fechafin: NgbDateStruct;
  deshabilitar: boolean;
  cargando: boolean;
  parametrosReporte: ParametrosReporte =  new ParametrosReporte();
  nombreReporte: string;
  reporteUrl: string; 
  dptosUsuario: any;
  unidades: any;

  constructor(
    private loginService: LoginService,
    private reporteService: ReportePersonalService,
    private usuarioService: UsuarioService
  ) {
    
  }

  ngOnInit() {
    this.tituloPanel = 'Reporte del Personal Médico';
    this.deshabilitar = false;
    this.cargando = false;
    this.parametrosReporte.iduo = 12;
    this.nombreReporte = this.tituloPanel;
    this.reporteUrl = '';
    this.getUnidadesOrganizacionales(1);

  }

  // getAllDepartamentosUsuario () {
  //   const { idusuario } = this.loginService.usuario;
  //   this.usuarioService.getAllDepartamentosUsuario(idusuario).subscribe((data) => {
  //     this.dptosUsuario = data.departamentos;
  //   });
  // }

  getUnidadesOrganizacionales (id) {    
    this.reporteService.getUnidadesOrganizacionales(id).subscribe((data) => {
      this.unidades = data;
    });
  }

  getCargarReporte(tipo: string) {
    this.parametrosReporte.tipo = tipo;
    this.parametrosReporte.usuario = this.loginService.usuario.usuario;
    this.cargando = true;
    if (tipo === 'pdf') {
      this.deletehijo();
    } else {

      this.getReportePersonal();
    }
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReportePersonal();
  }

  getReportePersonal() {   
    this.reporteService.getReportePersonal(this.parametrosReporte).pipe(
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

  // reporte excel crudo
  getCargarReporteExcel(tipo: string) {
    this.cargando = true;
    this.parametrosReporte.tipo = tipo;

    this.reporteService.getReporteePersonalExcel(this.parametrosReporte).pipe(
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

  elegirUnidad(e){
    this.parametrosReporte.unidadOrganizacional= e;
  }


}
