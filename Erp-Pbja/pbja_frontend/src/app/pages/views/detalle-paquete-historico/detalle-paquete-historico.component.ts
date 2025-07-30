import { Component, OnInit } from '@angular/core';
import { HistoricoSuppvService } from '../historico-suppv/historico-suppv.service';
import { PaqueteHabiltiadoSuppvHistorico } from '../../../entities/PaqueteHabiltiadoSuppvHistorico';
import { ParametroReporteHistorico } from '../../../entities/ParametroReporteHistorico';
import { UsuarioService } from '../usuario/usuario.service';
import { Departamento } from '../../../entities/departamento';
import { PuntoDistribucionHistorico } from '../../../entities/PuntoDistribucionHistorico';

import swal from 'sweetalert2';
import { NgbModal, NgbModalOptions } from '@ng-bootstrap/ng-bootstrap';

@Component({
  selector: 'app-detalle-paquete-historico',
  templateUrl: './detalle-paquete-historico.component.html',
  styleUrls: ['./detalle-paquete-historico.component.css'],
  styles: [`nz-select {
    width: 90%;
  }`]
})
export class DetallePaqueteHistoricoComponent implements OnInit {

  tituloPanel: string = 'Detalle de Registro de Paquete Entregado';

  paquetesHabilitados: PaqueteHabiltiadoSuppvHistorico[];
  parametroReporte: ParametroReporteHistorico = new ParametroReporteHistorico();
  departamentos: Departamento[] = [];
  puntosDistribucion: PuntoDistribucionHistorico[];
  cargandoReporte: boolean = false;
  reporteURL: string;
  nombreReporte: string = 'PaquetesHabilitados';
  tituloReporte: string = 'Reporte de Paquetes Habilitados por Usuario';

  modalOptionsPdf: NgbModalOptions;
  modalOptions: NgbModalOptions;

  constructor(
    private historicoSuppvService: HistoricoSuppvService,
    private usuarioService: UsuarioService,
    private ngModal:NgbModal,
  ) { 
    this.modalOptionsPdf= {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl',
    };
  }

  ngOnInit() {
    this.getAllPaquetesHabilitadosByUsuario();
    this.getAllDepartamento();
    this.getAllPuntoDistribucionHistorico();
  }

  getAllPaquetesHabilitadosByUsuario () {
    this.historicoSuppvService.getPaquetesHabilitadosByUsuario()
    .subscribe((response) => {
      this.paquetesHabilitados = response;
    });
  }

  getAllDepartamento () {
    this.usuarioService.getAllDepartamentosUsuarioBase().subscribe((data) => {
      this.departamentos = data.departamentos;
    });
  }

  getAllPuntoDistribucionHistorico () {
    this.historicoSuppvService.getPuntoDistribucionHistorico().subscribe((response) => {
      this.puntosDistribucion = response;
      this.puntosDistribucion.unshift({
        idPuntoDistribucionHistorico: 0,
        nombre: 'TODOS',
        estadoRegistro: true,
        usuarioCreacion: 'deybes.condori',
        direccion: '',
        fechaCreacion: undefined,
        hostCreacion: '',
        usuarioModificacion: '',
        fechaModificacion: undefined,
        hostModificacion: ''
      });
    });
  }

  getCargarReporte(tipo, mPdf) {
    this.parametroReporte.tipoReporte = tipo;
    
    if(this.parametroReporte.fechaInicio === undefined || this.parametroReporte.fechaFin === undefined) {
      swal.fire('Alerta!', `Debe ingresar la Fecha de Inicio y la Fecha Fin`, 'warning');
      return;
    }

    if (new Date(this.parametroReporte.fechaInicio) > new Date(this.parametroReporte.fechaFin)) {
        swal.fire('Alerta!', `La Fecha de Inicio no puede ser mayor que la Fecha Fin`, 'warning');
        return;
    }

    if(this.parametroReporte.departamento === undefined || this.parametroReporte.departamento === 0) {
      swal.fire('Alerta!', `Debe seleccionar un Departamento`, 'warning');
      return;
    }

    if(this.parametroReporte.puntoDistribucion === undefined) {
      swal.fire('Alerta!', `Debe seleccionar un Punto de Distribución`, 'warning');
      return;
    }
    
    this.ngModal.open(mPdf, this.modalOptionsPdf);

    this.cargandoReporte = true;
    if(tipo === 'pdf'){
      this.deletehijo();
    }
    
    this.getPaquetesHabilitados();
  }

  deletehijo(){
    var removetag = document.getElementById("pdfvizualizador");
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
  }

  getPaquetesHabilitados(){
    this.historicoSuppvService.getDetallePaqueteHabilitadoByUsuario(this.parametroReporte).subscribe( data=> {
      const file = new Blob([data], { type: 'application/'+this.parametroReporte.tipoReporte });
      this.reporteURL = window.URL.createObjectURL(file);
      this.cargandoReporte = false;
      this.visualizarReporte();
    })
  }

  visualizarReporte(){
    if(this.parametroReporte.tipoReporte == 'pdf'){

      const reporte = document.createElement("embed");
      reporte.setAttribute("style", "display:block;");
      reporte.src = this.reporteURL;
      reporte.type = "application/pdf"
      reporte.width = "100%"
      reporte.height = "600px"
      document.getElementById("pdfvizualizador").appendChild(reporte);
    }

    if(this.parametroReporte.tipoReporte== 'xlsx'){
      const reporte = document.createElement("a");
      reporte.setAttribute("style", "display:none;");
      document.body.appendChild(reporte);
      reporte.href = this.reporteURL;
      reporte.download = this.nombreReporte + "." + this.parametroReporte.tipoReporte;
      reporte.click();
    }
  }

  getCargarReporteExcel(tipo:string){
    this.parametroReporte.tipoReporte = tipo;
    this.cargandoReporte = true;

    this.getPaquetesHabilitadosExcel();
  }

  getPaquetesHabilitadosExcel(){
    this.historicoSuppvService.getDetallePaqueteHabilitadoByUsuarioExcel(this.parametroReporte).subscribe( data=> {
      const file = new Blob([data], { type: 'application/'+this.parametroReporte.tipoReporte });
      this.reporteURL = window.URL.createObjectURL(file);
      this.cargandoReporte = false;
      this.visualizarReporte();
    })
  }

  getCargarReporteResumen(tipo, mResumenPdf) {
    this.parametroReporte.tipoReporte = tipo;
    
    if(this.parametroReporte.fechaInicio === undefined || this.parametroReporte.fechaFin === undefined) {
      swal.fire('Alerta!', `Debe ingresar la Fecha de Inicio y la Fecha Fin`, 'warning');
      return;
    }

    if (new Date(this.parametroReporte.fechaInicio) > new Date(this.parametroReporte.fechaFin)) {
        swal.fire('Alerta!', `La Fecha de Inicio no puede ser mayor que la Fecha Fin`, 'warning');
        return;
    }

    if(this.parametroReporte.departamento === undefined || this.parametroReporte.departamento === 0) {
      swal.fire('Alerta!', `Debe seleccionar un Departamento`, 'warning');
      return;
    }
    
    this.ngModal.open(mResumenPdf, this.modalOptionsPdf);

    this.cargandoReporte = true;

    this.deletehijo();
    
    this.getPaquetesHabilitadosResumen();
  }

  getPaquetesHabilitadosResumen(){
    this.historicoSuppvService.getDetallePaqueteHabilitadoResumenByUsuario(this.parametroReporte).subscribe( data=> {
      const file = new Blob([data], { type: 'application/'+this.parametroReporte.tipoReporte });
      this.reporteURL = window.URL.createObjectURL(file);
      this.cargandoReporte = false;
      this.visualizarReporte();
    })
  }

  close() {
    this.ngModal.dismissAll();
  }
}
