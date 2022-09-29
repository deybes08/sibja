import { Component, OnInit } from '@angular/core';
import {ParametrosBusquesdaPermisos, TipoEstado} from '../../../parametros/ParametrosBusquesdaPermisos';
import {fecha, mensajes} from '../../../config/constantes';
import {LoginService} from '../login/login.service';
import {Permiso} from '../../../entities/Permiso';
import {PermisoService} from '../permiso/permiso.service';
import {tap} from 'rxjs/operators';
import {NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import {RevisionPermisosService} from '../revision-permisos/revision-permisos.service';
import {RevisionPermiso} from '../../../entities/RevisionPermiso';
import swal from 'sweetalert2';

@Component({
  selector: 'app-autorizar-permisos',
  templateUrl: './autorizar-permisos.component.html',
  styleUrls: []
})
export class AutorizarPermisosComponent implements OnInit {

  tituloPanel: string;
  parametrosBusqueda: ParametrosBusquesdaPermisos;
  cargando: boolean;
  permisos: Permiso[];
  total: number;
  modalOptions: NgbModalOptions;
  nombrePersonaPermiso: string;
  estado: TipoEstado;
  observacion: string;
  dataEnviar: {};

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
  }

  ngOnInit() {
    this.tituloPanel = 'AUTORIZAR PERMISOS SOLICITADOS';
    this.parametrosBusqueda = new ParametrosBusquesdaPermisos(TipoEstado.TODOS, '2022-01-01', fecha(new Date()),
      '08:00', '16:30', this.loginService.usuario.idusuario);
    this.cargando = false;
    this.pagina = 0;
    this.estado = TipoEstado.AUTORIZADO;
    this.observacion = '';
    this.getAllPermisosUsuario(this.parametrosBusqueda);
  }

  // Lista todos los permisos solicitados por el usuario logueado
  getAllPermisosUsuario(parametros: ParametrosBusquesdaPermisos) {
    const { estado, fechaInicio, fechaFin, horaInicio, horaFin, idusuario } = parametros;
    const _estado = estado === TipoEstado.TODOS ? '*' : estado;
    this.cargando = true;
    this.permisoService.listarPermisosUsuario(this.pagina, _estado, fechaInicio, fechaFin, idusuario)
      .pipe(
        tap(response => {
          (response.content as Permiso[]).forEach(permiso => {});
        })
      ).subscribe((data) => {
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

    this.getAllPermisosUsuario(this.parametrosBusqueda);
  }

  buscarRegistros(parametros: ParametrosBusquesdaPermisos) {
    this.getAllPermisosUsuario(parametros);
  }

  cambioPagina(event) {
    this.pagina = event - 1;
    this.getAllPermisosUsuario(this.parametrosBusqueda);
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
      this.getAllPermisosUsuario(this.parametrosBusqueda);
      this.close();
    }, error => {
      console.log('Ha ocurrido un error', error);
    });
  }

  close(): void {
    this.ngModal.dismissAll();
  }
}
