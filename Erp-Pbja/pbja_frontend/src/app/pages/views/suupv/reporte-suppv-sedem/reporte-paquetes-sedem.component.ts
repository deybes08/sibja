import { Component, OnInit } from '@angular/core';
import {catchError} from 'rxjs/operators';
import swal from 'sweetalert2';
import {throwError} from 'rxjs';
import { ReporteSuppvService } from '../reporte/reporte-suppv.service';
import { UsuarioService } from '../../usuario/usuario.service';
import { MunicipioService } from '../../services/municipio/municipio.service';


@Component({
  selector: 'app-reporte-paquetes-sedem',
  templateUrl: './reporte-paquetes-sedem.component.html'
})
export class ReportePaquetesSedemComponent implements OnInit {
  
  cargando: boolean;
  nombreReporte: string;
  reporteUrl: string; 
  tipo:string;
  desde:string;
  hasta:string;
  dptosUsuario:any=[];
  idDepartamento:number=0;
  municipios:any=[];
  idMunicipio:number=0;
  repo:boolean=true;

  constructor(
    private reportesSuppvService: ReporteSuppvService,
    private usuarioService: UsuarioService,
    private municipioService: MunicipioService
  ) { }

  ngOnInit() {
    this.cargando = false;
    this.reporteUrl = '';
    this.getAllDepartamentosUsuario();
  }

  getAllDepartamentosUsuario () {
    this.usuarioService.getAllDepartamentosUsuarioBase().subscribe((data) => {
      this.dptosUsuario = data.departamentos;
    });
  }

  getAllMunicipios () {
    this.municipioService.getMunicipioXDepartamento(this.idDepartamento).subscribe((data) => {
      this.municipios = data;
      this.idMunicipio = 0;
    });
  }

  getCargarReporte(tipo:string){
    this.cargando = true;
    if (tipo === 'pdf') {
      this.tipo = 'pdf';
      this.deletehijo();
    } else {
      this.tipo = 'xlsx';
      this.getReporte();
    }

  }
  getCargarReporteExcel(tipo:string){
    // this.cargando = true;

    // this.reporteService.getReportePaquetesSedem(this.parametrosReportePersonal).pipe(
    //   catchError(e => {
    //     swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
    //     this.cargando = false;
    //     return throwError(e);
    //   })
    // ).subscribe(data => {
    //   const file = new Blob([data], {type: 'application/' + this.parametrosReportePersonal.tipo});
    //   this.reporteUrl = window.URL.createObjectURL(file);
    //   this.cargando = false;
    //   this.visualizarReporte();
    // });
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporte();
  }

  getReporte() { 
    if(this.repo){
      this.reportesSuppvService.getReportePaquetesSedem(this.desde, this.hasta, this.tipo, this.idDepartamento, this.idMunicipio).pipe(
        catchError(e => {
          swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
          this.cargando = false;
          return throwError(e);
        })
      ).subscribe(data => {
        const file = new Blob([data], {type: 'application/' + this.tipo});
        this.reporteUrl = window.URL.createObjectURL(file);
        this.cargando = false;
        this.visualizarReporte();
      });
    }else{
      this.reportesSuppvService.getReportePaquetesEntregadosSedem(this.desde, this.hasta, this.tipo, this.idDepartamento, this.idMunicipio).pipe(
        catchError(e => {
          swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
          this.cargando = false;
          return throwError(e);
        })
      ).subscribe(data => {
        const file = new Blob([data], {type: 'application/' + this.tipo});
        this.reporteUrl = window.URL.createObjectURL(file);
        this.cargando = false;
        this.visualizarReporte();
      });
    }
  }

  visualizarReporte() {
    if (this.tipo === 'pdf') {

      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizador').appendChild(reporte);
    }

    if (this.tipo === 'xlsx') {
      const reporte = document.createElement('a');
      reporte.setAttribute('style', 'display:none;');
      document.body.appendChild(reporte);
      reporte.href = this.reporteUrl;
      reporte.download = this.nombreReporte + '.' + this.tipo;
      reporte.click();
    }

  }

}
