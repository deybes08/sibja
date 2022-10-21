import {Component, OnInit} from '@angular/core';
import {fecha} from '../../../config/constantes';
import {LoginService} from '../login/login.service';
import {Permiso} from '../../../entities/Permiso';
import {PermisoService} from '../permiso/permiso.service';
import {catchError, tap} from 'rxjs/operators';
import {NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import {RevisionPermisosService} from '../revision-permisos/revision-permisos.service';
import {RevisionPermiso} from '../../../entities/RevisionPermiso';
import swal from 'sweetalert2';
import {ParametrosBusquedaAutorizarPermisos, TipoEstado} from '../../../parametros/ParametrosBusquedaAutorizarPermisos';
import {ParametrosReporteSolicitudPermisos} from '../../../parametros/ParametrosReporteSolicitudPermisos';
import {throwError} from 'rxjs';

@Component({
  selector: 'app-autorizar-permisos',
  templateUrl: './autorizar-permisos.component.html',
  styleUrls: []
})
export class AutorizarPermisosComponent implements OnInit {

  tituloPanel: string;
  parametrosBusqueda: ParametrosBusquedaAutorizarPermisos;
  cargando: boolean;
  permisos: Permiso[];
  total: number;
  modalOptions: NgbModalOptions;
  nombrePersonaPermiso: string;
  estado: TipoEstado;
  observacion: string;
  dataEnviar: {};
  modalOptionsReporte: NgbModalOptions;
  cargandoReporte: boolean;
  parametros: ParametrosReporteSolicitudPermisos;
  reporteUrl: string;

  /********** paginador **************/
  itemsPage: number;
  currenPage: number;
  totalElements: number;
  totalPages: number;
  pagina: number;
  buscar: string;
  pageSize: number;

  constructor(
    private ngModal: NgbModal,
    private loginService: LoginService,
    private permisoService: PermisoService,
    private revisionPermisoService: RevisionPermisosService
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'md',
      centered: true
    };
    this.modalOptionsReporte = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      centered: true,
      size: 'xl'
    };
  }

  ngOnInit() {
    this.tituloPanel = 'AUTORIZAR PERMISOS SOLICITADOS';
    this.parametrosBusqueda = new ParametrosBusquedaAutorizarPermisos(TipoEstado.TODOS, '2022-01-01', fecha(new Date()),
      '08:00', '16:30', this.loginService.usuario.idusuario, ' ');
    this.cargando = false;
    this.pagina = 0;
    this.estado = TipoEstado.AUTORIZADO;
    this.observacion = '';
    this.getAllPermisos(this.parametrosBusqueda);
    this.cargandoReporte = false;
    this.parametros = new ParametrosReporteSolicitudPermisos(TipoEstado.TODOS, '2022-01-01', fecha(new Date()), 'pdf',
      this.loginService.usuario.usuario);
    this.reporteUrl = '';
  }

  // Lista todos los permisos solicitados por el usuario logueado
  getAllPermisos(parametros: ParametrosBusquedaAutorizarPermisos) {
    const { estado, fechaInicio, fechaFin, horaInicio, horaFin, idusuario, valor } = parametros;
    const _estado = estado === TipoEstado.TODOS ? '*' : estado;
    this.cargando = true;
    this.permisoService.listarTodosLosPermisos(this.pagina, valor, _estado, fechaInicio, fechaFin)
      .pipe(
        tap(response => {
          (response.content as Permiso[]).forEach(permiso => {});
        })
      ).subscribe((data) => {
      console.log('permisos', data);
      this.permisos = data.content as Permiso[];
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
    this.parametrosBusqueda.valor = ' ';

    this.getAllPermisos(this.parametrosBusqueda);
  }

  buscarRegistros(parametros: ParametrosBusquedaAutorizarPermisos) {
    this.getAllPermisos(parametros);
  }

  cambioPagina(event) {
    this.pagina = event - 1;
    this.getAllPermisos(this.parametrosBusqueda);
  }

  autorizarRechazar(permiso: Permiso, autorizar_rechazar) {
    this.ngModal.open(autorizar_rechazar, this.modalOptions);
    const { filePersonal } = permiso;
    this.nombrePersonaPermiso = filePersonal['empleado'].nombres + ' ' + filePersonal['empleado'].primerApellido;
    const objClonadoPermiso = JSON.parse(JSON.stringify(permiso));
    delete objClonadoPermiso.tipoPermiso;
    delete objClonadoPermiso.horaInicio;
    delete objClonadoPermiso.horaTermino;
    delete objClonadoPermiso.concepto;
    delete objClonadoPermiso.motivo;

    this.dataEnviar = {
      justificacion: objClonadoPermiso,
      personaRevisora: this.loginService.usuario.persona
    };


  }

  crearRevision() {
    this.dataEnviar['observacionSuperior'] = this.observacion;
    this.dataEnviar['aprobado'] = this.estado === 'AUTORIZADO';
    this.revisionPermisoService.createRevisionPermiso(this.dataEnviar, this.estado).subscribe((data: RevisionPermiso) => {
      if (this.estado === 'AUTORIZADO') {
        swal.fire('Permiso Autorizado', 'La solicitud del permiso ha sido autorizado correctamente', 'success');
      } else {
        swal.fire('Permiso Rechazado', 'La solicitud del permiso ha sido rechazado', 'warning');
      }
      this.dataEnviar = {};
      this.getAllPermisos(this.parametrosBusqueda);
      this.close();
    }, error => {
      console.log('Ha ocurrido un error', error);
    });
  }

  // Metodos para reportes
  openModalReporte(reporte) {
    this.vaciarParametros();
    this.ngModal.open(reporte, this.modalOptionsReporte);
  }

  getCargarReporte(tipo: string) {
    this.parametros.tipo = tipo;
    if (tipo === 'pdf') {
      this.deletehijo();
    } else {

      this.getReporteListaSolicitudParmisos();
    }
  }

  getReporteListaSolicitudParmisos() {
    this.cargandoReporte = true;
    this.permisoService.getReporteListaSolicitudPermiso(this.parametros).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        return throwError(e);
      })
    ).subscribe(data => {
      this.cargandoReporte = false;
      const file = new Blob([data], {type: 'application/' + this.parametros.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
      this.visualizarReporte();
    });
  }

  deletehijo() {
    const removetag = document.getElementById('pdfvizualizador');
    while (removetag.firstChild) {
      removetag.removeChild(removetag.firstChild);
    }
    this.getReporteListaSolicitudParmisos();
  }

  visualizarReporte() {
    if (this.parametros.tipo === 'pdf') {

      const reporte = document.createElement('embed');
      reporte.setAttribute('style', 'display:block;');
      reporte.src = this.reporteUrl;
      reporte.type = 'application/pdf';
      reporte.width = '100%';
      reporte.height = '600px';
      document.getElementById('pdfvizualizador').appendChild(reporte);
    }

    if (this.parametros.tipo === 'xlsx') {
      const reporte = document.createElement('a');
      reporte.setAttribute('style', 'display:none;');
      document.body.appendChild(reporte);
      reporte.href = this.reporteUrl;
      reporte.download = 'SolicitudPermisos.' + this.parametros.tipo;
      reporte.click();
    }

  }

  vaciarParametros() {
    this.parametros = new ParametrosReporteSolicitudPermisos(TipoEstado.TODOS, '2022-01-01', fecha(new Date()), 'pdf',
      this.loginService.usuario.usuario);
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
