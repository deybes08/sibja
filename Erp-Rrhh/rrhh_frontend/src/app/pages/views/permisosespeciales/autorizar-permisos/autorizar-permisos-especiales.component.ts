import { Component, OnInit } from '@angular/core';
import {ParametrosBusquesdaPermisos, TipoEstado} from '../../../../parametros/ParametrosBusquesdaPermisos';
import {fecha, mensajes} from '../../../../config/constantes';
import {LoginService} from '../../login/login.service';
import {Permiso} from '../../../../entities/Permiso';
import {tap} from 'rxjs/operators';
import {NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import {RevisionPermisosService} from '../../revision-permisos/revision-permisos.service';
import {RevisionPermiso} from '../../../../entities/RevisionPermiso';
import swal from 'sweetalert2';
import { PermisoEspecial } from '../../../../entities/PermisoEspecial';
import { PermisoEspecialService } from '../../permisosespeciales/permisoEspecial.service'; 
import {catchError} from 'rxjs/operators';
import {throwError} from 'rxjs';
import { CronogramaReposicionPermisoService } from '../cronogramaReposicionPermiso.service';
import { CronogramaReposicionPermiso } from '../../../../entities/CronogramaReposicionPermiso';

@Component({
  selector: 'app-autorizar-permisos',
  templateUrl: './autorizar-permisos.component.html'
})
export class AutorizarPermisosEspecialesComponent implements OnInit {

  tituloPanel: string;
  parametrosBusqueda: ParametrosBusquesdaPermisos;
  cargando: boolean;
  permisos: PermisoEspecial[];
  total: number;
  modalOptions: NgbModalOptions;
  nombrePersonaPermiso: string;
  estado: TipoEstado;
  observacion: string;
  dataEnviar: {};
  modalOptionsReporte: NgbModalOptions;
  permisoElegido : PermisoEspecial;

  /********** paginador **************/
  itemsPage: number;
  currenPage: number;
  totalElements: number;
  totalPages: number;
  pagina: number;
  buscar: string;
  pageSize: number;
  reporteUrl:string;

  permisosCronograma: CronogramaReposicionPermiso;
  permisoEspecial: PermisoEspecial;

  constructor(
    private ngModal: NgbModal,
    private loginService: LoginService,
    private permisoService: PermisoEspecialService,
    private permisoEspecialService: PermisoEspecialService,
    private cronogramaReposicionPermisoService: CronogramaReposicionPermisoService
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl',
      centered: true
    };
    this.modalOptionsReporte = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.tituloPanel = 'AUTORIZAR PERMISOS ESPECIALES (8 Hrs.)';
    this.parametrosBusqueda = new ParametrosBusquesdaPermisos(TipoEstado.TODOS, '2022-01-01', fecha(new Date()),
      '08:00', '16:30', this.loginService.usuario.idusuario);
    this.cargando = false;
    this.pagina = 0;
    this.estado = TipoEstado.AUTORIZADO;
    this.observacion = '';
    this.getAllPermisosUsuario(this.parametrosBusqueda);
    this.permisoEspecial= new PermisoEspecial();
  }

  // Lista todos los permisos solicitados por el usuario logueado
  getAllPermisosUsuario(parametros: ParametrosBusquesdaPermisos) {
    const { estado, fechaInicio, fechaFin, horaInicio, horaFin, idusuario } = parametros;
    const _estado = estado === TipoEstado.TODOS ? '*' : estado;
    this.cargando = true;
    this.permisoService.getAllPermisoEspecialporTipo(this.parametrosBusqueda.estado, this.parametrosBusqueda.fechaInicio, this.parametrosBusqueda.fechaFin)
      .pipe(
        tap(response => {
          (response.content as Permiso[]).forEach(permiso => {});
        })
      ).subscribe((data) => {
      this.permisos = data.content as PermisoEspecial[];
      this.total = data.totalElements;
      this.itemsPage = data.pageable.pageSize;
      this.currenPage = data.pageable.pageNumber + 1;
      this.totalElements = data.totalElements;
      this.totalPages = data.totalPages;
      this.cargando = false;
    });
  }

  vaciarCampos() {
    this.parametrosBusqueda.estado = TipoEstado.TODOS;
    this.parametrosBusqueda.fechaInicio = '2022-01-01';
    this.parametrosBusqueda.fechaFin = fecha(new Date());
    this.parametrosBusqueda.horaInicio = '08:00';
    this.parametrosBusqueda.horaFin = '16:30';

    this.getAllPermisosUsuario(this.parametrosBusqueda);
  }

  buscarRegistros(parametros: ParametrosBusquesdaPermisos) {
    this.getAllPermisosUsuario(parametros);
  }

  cambioPagina(event) {
    this.pagina = event - 1;
    this.getAllPermisosUsuario(this.parametrosBusqueda);
  }

  autorizarRechazar(permiso: PermisoEspecial, autorizar_rechazar) {
    this.permisoElegido = permiso;
    this.getAllCronogramaReposicionPermiso(permiso.idJustificacion);
    this.ngModal.open(autorizar_rechazar, this.modalOptions);
  }

  crearRevision() {
    console.log(this.observacion, this.estado);
    this.permisoEspecial.observacion= this.observacion;
    this.permisoEspecial.estadoJustificacion= this.estado;

    this.permisoEspecialService.revisarPermisoEspecial(this.permisoEspecial, this.permisoElegido.idJustificacion).subscribe((data) => {
      if (this.estado === 'AUTORIZADO') {
        swal.fire('Permiso Autorizado', 'La solicitud del permiso ha sido autorizado correctamente', 'success');
      } else {
        swal.fire('Permiso Rechazado', 'La solicitud del permiso ha sido rechazado', 'warning');
      }

      this.getAllPermisosUsuario(this.parametrosBusqueda);
      this.close();
    }, error => {
      console.log('Ha ocurrido un error', error);
    });
  }

  close(): void {
    this.ngModal.dismissAll();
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

  imprimir(item, reporteModal){
    this.ngModal.open(reporteModal, this.modalOptionsReporte);
    this.cargando = true;
    this.permisoEspecialService.getReportePermisoEspecial(item.idJustificacion).pipe(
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

  closeReporte(): void {
    this.ngModal.dismissAll();

  }

  getAllCronogramaReposicionPermiso(id) {
    this.cronogramaReposicionPermisoService.getAllCronograma(id).subscribe((response) => {
      this.permisosCronograma = response;      

    });
  }

}
