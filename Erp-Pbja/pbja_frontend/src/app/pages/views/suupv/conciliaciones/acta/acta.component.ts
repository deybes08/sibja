import { Component, OnInit } from '@angular/core';
import {catchError} from 'rxjs/operators';
import swal from 'sweetalert2';
import {throwError} from 'rxjs';
import { ConciliacionesService } from '../conciliaciones.service';
import { UsuarioService } from '../../../usuario/usuario.service';
import { Gestion } from '../../../../../entities/bja/Gestion';
import { GestionService } from '../../../services/gestion/gestion.service';

@Component({
  selector: 'app-acta',
  templateUrl: './acta.component.html'
})
export class ActaComponent implements OnInit {

  cargando: boolean;
  nombreReporte: string;
  reporteUrl: string; 
  mes:number;
  idDepartamento:number;
  dptosUsuario:any=[];
  meses: any = [
    { idMes: 1, mes: "ENERO" },
    { idMes: 2, mes: "FEBRERO" },
    { idMes: 3, mes: "MARZO" },
    { idMes: 4, mes: "ABRIL" },
    { idMes: 6, mes: "MAYO" },
    { idMes: 6, mes: "JUNIO" },
    { idMes: 7, mes: "JULIO" },
    { idMes: 8, mes: "AGOSTO" },
    { idMes: 9, mes: "SEPTIEMBRE" },
    { idMes: 10, mes: "OCTUBRE" },
    { idMes: 11, mes: "NOVIEMBRE" },
    { idMes: 12, mes: "DICIEMBRE" },
  ];
  gestion: Gestion = new Gestion();
  gestiones: Gestion[];

  constructor(
    private conciliacionesService:ConciliacionesService,
    private usuarioService: UsuarioService,
    private gestionService: GestionService,
  ) { }

  ngOnInit() {
    this.cargando = false;
    this.reporteUrl = '';
    this.getAllDepartamentosUsuario();
    this.getAllGestion();
  }

  getAllGestion() {
    this.gestionService.getAllGestion().subscribe((response) => {
      this.gestiones = response;      
    });
  }

  getAllDepartamentosUsuario () {
    this.usuarioService.getAllDepartamentosUsuarioBase().subscribe((data) => {
      this.dptosUsuario = data.departamentos;
    });
  }

  getCargarReporte(){
    this.cargando = true;
    this.deletehijo();
  }
  
  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporte();
  }

  getReporte() { 
    this.conciliacionesService.getActa(Number(this.gestion),this.mes,this.idDepartamento).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        this.cargando = false;
        return throwError(e);
      })
    ).subscribe(data => {
      const file = new Blob([data], {type: 'application/pdf'});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.cargando = false;
      this.visualizarReporte();
    });
  }

  visualizarReporte() {
    const reporte = document.createElement('embed');
    reporte.setAttribute('style', 'display:block;');
    reporte.src = this.reporteUrl;
    reporte.type = 'application/pdf';
    reporte.width = '100%';
    reporte.height = '600px';
    document.getElementById('pdfvizualizador').appendChild(reporte);    
  }

}
