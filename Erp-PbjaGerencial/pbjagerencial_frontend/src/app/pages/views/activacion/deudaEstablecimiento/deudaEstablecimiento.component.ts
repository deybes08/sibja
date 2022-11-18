import { Component, OnInit } from '@angular/core';
import { verificadorFiltroReporte } from '../../../../config/constantes';
import { Activacion } from '../../../../entities/activacion';
import { Departamento } from '../../../../entities/departamento';
import { ParametrosReporte } from '../../../../entities/parametrosReporte';
import { Usuario } from '../../../../entities/usuario';
import { LoginService } from '../../login/login.service';
import { UsuarioService } from '../../usuario/usuario.service';
import { ActivacionService } from '../activacion.service';

@Component({
  selector: 'app-deudaEstablecimiento',
  templateUrl: './deudaEstablecimiento.component.html'
})
export class DeudaEstablecimientoComponent implements OnInit {

  tituloPanel :String = "Observaciones de la Activacion";
  titulo: String;
  reporteURL: string;
  nombreReporte: string = 'ObservacionesActivacion';

  dparametrosReporte: ParametrosReporte = new ParametrosReporte(); 
  deshabilitar: Boolean = false;
  carga: boolean = false;

  dactivacions: Activacion[];
  dactivacion: Activacion;
  /*Usuario*/
  dusuario: Usuario = new Usuario();
  dtipoactivacions = [];
  dtipoactivacion: string;

  dgestions = [];
  dgestion: string;

  constructor(private activacionService: ActivacionService, private loginService : LoginService,private usuarioService: UsuarioService) {

    }

  ngOnInit() {   
    this.dtipoactivacions = [{id:'Sintesis',desc:'Activacion por Sintesis'},{id:'Abono',desc:'Activacion por Abono'}];
    this.dgestions = [{id:'2021',desc:'2021'},{id:'2022',desc:'2022'}];
    this.dusuario = JSON.parse(this.loginService.leerCookie('usuario')) as Usuario;
  }

  getTipoActivacion() { 
    console.info('tipoactivacion', this.dtipoactivacion);
    console.info('gestion', this.dgestion);
    this.activacionService.getTipoActivacion(this.dtipoactivacion, this.dgestion)
    .subscribe((response) => {
      this.dactivacions = response;
    });
  }

  getCargarReporte(tipo:string){
    console.info(this.dparametrosReporte);
    this.dparametrosReporte.tipo = tipo;
    this.dparametrosReporte.usuario = this.loginService.usuario.usuario;
    this.dparametrosReporte = verificadorFiltroReporte(this.dparametrosReporte);
    this.carga = true;
    if(tipo === 'pdf'){
      this.deletehijo();
    }
    this.getObservacionesPorActivacion();
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getObservacionesPorActivacion(){
    this.activacionService.getObservacionesPorActivacion(this.dparametrosReporte).subscribe( data=> {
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
    //this.deletehijo();
    this.getObservacionesPorActivacionExcel();
  }

  getObservacionesPorActivacionExcel(){
    this.activacionService.getObservacionesPorActivacionExcel(this.dparametrosReporte).subscribe( data=> {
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
  }  

}
