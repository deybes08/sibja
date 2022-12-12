import {Component, OnInit} from '@angular/core';
import {NgbDateStruct} from '@ng-bootstrap/ng-bootstrap';
import {LoginService} from '../../login/login.service';
import {ReportePersonalService} from '../reporte-personal.service';
import {catchError} from 'rxjs/operators';
import swal from 'sweetalert2';
import {throwError} from 'rxjs';
import {ParametrosReportePersonal} from '../../../../parametros/ParamentrosReportePersonal';
import { InfraestructuraService } from '../../infraestructura/infraestructura.service';
import { Departamento } from '../../../../entities/departamento';
import { Municipio } from '../../../../entities/Municipio';
import { MunicipioService } from '../../municipio/municipio.service';
import {UsuarioService} from '../../usuario/usuario.service';

@Component({
  selector: 'app-reporte-acefalias-municipios',
  templateUrl: './reporte-acefalias-municipios.component.html',
  styles: [`nz-select {
    width: 100%;
  }`]
})
export class ReporteAcefaliasMunicipiosComponent implements OnInit {

  tituloPanel: string;
  fechainicio: NgbDateStruct;
  fechafin: NgbDateStruct;
  deshabilitar: boolean;
  cargando: boolean;
  parametrosReportePersonal: ParametrosReportePersonal =  new ParametrosReportePersonal();
  nombreReporte: string;
  reporteUrl: string; 
  dptosUsuario: any;
  infraestructuras: any;
  unidades: any;
  departamentos: Departamento[];
  municipios: Municipio[];
  departamento: string;
  municipio: string;
  
  constructor(
    private loginService: LoginService,
    private reporteService: ReportePersonalService,
    private infraestructuraService: InfraestructuraService,
    private usuarioService: UsuarioService,
    private municipioService: MunicipioService
  ) {
    
  }

  ngOnInit() {
    this.tituloPanel = 'Reporte de Acefalias por Municipios';
    this.deshabilitar = false;
    this.cargando = false;
    this.parametrosReportePersonal.iduo = '0';
    this.parametrosReportePersonal.idInfraestructura= '0';
    this.parametrosReportePersonal.condicionLaboral= '0';
    this.nombreReporte = this.tituloPanel;
    this.reporteUrl = '';
    this.getAllInfraestructura();
    this.getAllDepartamentosActivos(); 
    this.departamento= '0';
    this.municipio= '0';
  }

  getUnidadesOrganizacionales (id) {    
    this.reporteService.getUnidadesInfraestructura(id).subscribe((data) => {
      this.unidades = data;
      if(this.parametrosReportePersonal.idInfraestructura=='0'){
        this.parametrosReportePersonal.iduo = '0';
      }else{
        this.parametrosReportePersonal.iduo = this.unidades[0].iduo;
      }      
    });
  }

  getAllInfraestructura () {    
    this.infraestructuraService.getAllInfraestructura().subscribe((data) => {
      this.infraestructuras = data;
    });
  }
  
  getCargarReporte(tipo: string) {
    this.parametrosReportePersonal.tipo = tipo;
    this.parametrosReportePersonal.usuario = this.loginService.usuario.usuario;
    this.parametrosReportePersonal.idInfraestructura = this.departamento;
    this.parametrosReportePersonal.iduo = this.municipio;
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
    
    this.reporteService.getReportePersonalAcefaliasMunicipios(this.parametrosReportePersonal).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/' + this.parametrosReportePersonal.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporte();
    });
   
  }

  // reporte excel crudo
  getCargarReporteExcel(tipo: string) {
    this.cargando = true;
    this.parametrosReportePersonal.tipo = tipo;

    this.reporteService.getReportePersonalAcefaliasMunicipiosExcel(this.parametrosReportePersonal).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/' + this.parametrosReportePersonal.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporte();
    });
    
  }

  visualizarReporte() {
    if (this.parametrosReportePersonal.tipo === 'pdf') {

      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizador').appendChild(reporte);
    }

    if (this.parametrosReportePersonal.tipo === 'xlsx') {
      const reporte = document.createElement('a');
      reporte.setAttribute('style', 'display:none;');
      document.body.appendChild(reporte);
      reporte.href = this.reporteUrl;
      reporte.download = this.nombreReporte + '.' + this.parametrosReportePersonal.tipo;
      reporte.click();
    }

  }

  getAllDepartamentosActivos() {
    const {idusuario} = this.loginService.usuario;
    
    this.usuarioService.getAllDepartamentosUsuario(idusuario).subscribe((data) => {
      this.departamentos = data.departamentos;
    });
  }

  
  getMunicipiosDisponiblesForAsignacion() { 
    this.municipios = [];
    this.municipioService.getAllMunicipiosPorDepartamento(Number(this.departamento))
    .subscribe((response) => {
      this.municipios = response;
    });    
  }

}
