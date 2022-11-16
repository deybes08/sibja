import {Component, OnInit} from '@angular/core';
import {Router} from '@angular/router';
import {NgbCalendar, NgbDate, NgbDatepickerConfig, NgbDateStruct, NgbModal, NgbModalOptions} from '@ng-bootstrap/ng-bootstrap';
import {tap} from 'rxjs/operators';
import swal from 'sweetalert2';
import {PaginadorService} from '../../../components/paginador/paginador.service';
import {Empleado} from '../../../entities/empleado';
import {FilePersonal} from '../../../entities/filepersonal';
import {LoginService} from '../login/login.service';
import {TipoPermisoService} from '../tipo-permiso/tipo-permiso.service';
import {TipoPermiso} from '../../../entities/TipoPermiso';
import {fecha, formatdatepicker, formatofecha, mensajes} from '../../../config/constantes';
import {FilePersonalService} from '../filepersonal/file-personal.service';
import {PermisoService} from '../permiso/permiso.service';
import {Permiso} from '../../../entities/Permiso';
import {ParametrosBusquesdaPermisos, TipoEstado} from '../../../parametros/ParametrosBusquesdaPermisos';
import {RevisionPermisosService} from '../revision-permisos/revision-permisos.service';
import {RevisionPermiso} from '../../../entities/RevisionPermiso';
import {ParametrosReporte} from '../../../parametros/ParametrosReporte';
import {catchError} from 'rxjs/operators';
import {throwError} from 'rxjs';
import {
  calcularHorasAcumuladas,
  desabilitarFechas,
  getCongiguracionCalendario,
  getDiaSemana,
  getFechaInicio,
  getTotalDiasMes
} from './calculos';
import {PermisoHorasDto} from '../../../entities/PermisoHorasDto';


@Component({
  selector: 'app-kardexlicencias',
  templateUrl: './kardexlicencias.component.html',
  styleUrls: []
})
export class KardexlicenciasComponent implements OnInit {

  tituloPanel: string;
  modalOptions: NgbModalOptions;
  modalOptionsDetalle: NgbModalOptions;
  valorHoraInicioModal: string;
  valorHoraTerminoModal: string;
  total: number;
  titulo: string;
  filespersonal: FilePersonal[];
  filepersonal: FilePersonal;
  nuevo: Boolean;
  estadoBoton: boolean;
  empleado: Empleado;
  rutaArchivoAdjunto: string = '';
  rutaImagen: string = '';

  tipoPermisos: TipoPermiso[];
  tipoPermiso: TipoPermiso;
  mensajesError: object = {};
  motivo: string;
  permisos: Permiso[];
  permiso: Permiso;
  parametrosBusqueda: ParametrosBusquesdaPermisos;
  cargando: boolean;
  idJustificacion: number;
  fechaSolicitud: Date;
  pFechas: boolean;
  detallePermiso: {};
  parametrosReporte: ParametrosReporte;
  reporteUrl: string;
  cargandoReporte: boolean;
  modalOptionsReporte: NgbModalOptions;
  smsHoras: string;
  isDisabledHoras: boolean;

  /********** calendar **************/
  date: { year: number, month: number };
  valorFechaInicioModal: NgbDateStruct;
  valorFechaTerminoModal: NgbDateStruct;
  isDisabledInicio;
  isDisabledFin;
  dateSelect: NgbDateStruct;
  minDateInicio: NgbDateStruct;
  minDateFin: NgbDateStruct;
  valorFechaSolicitudHora: NgbDateStruct;
  isDisabledFechaHora;

  /********** paginador **************/
  itemsPage: number;
  currenPage: number;
  totalElements: number;
  totalPages: number;
  pagina: number;
  buscar: string;
  pageSize: number;

  constructor(
    private loginService: LoginService,
    private router: Router,
    private ngModal: NgbModal,
    private paginadorService: PaginadorService,
    private tipoPermisoService: TipoPermisoService,
    private filePersonalService: FilePersonalService,
    private permisoService: PermisoService,
    private revisionPermisoService: RevisionPermisosService,
    private calendar: NgbCalendar,
    private config: NgbDatepickerConfig
  ) {
    this.modalOptions = {
      backdrop: 'static',
      backdropClass: 'customBackdrop',
      keyboard: false,
      size: 'lg',
      centered: true
    };
    this.modalOptionsDetalle = {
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

    config.outsideDays = 'hidden'; // se ocultan los días que no pertenencen al mes
    const hoy = new Date();
    this.dateSelect = new NgbDate(hoy.getFullYear(), hoy.getMonth() + 1, hoy.getDate() + 1);
    config.minDate = { year: hoy.getFullYear(), month: hoy.getMonth() + 1, day: hoy.getDay() };

  }

  ngOnInit() {
    this.tituloPanel = 'PERMISOS SOLICITADOS';
    this.parametrosBusqueda = new ParametrosBusquesdaPermisos(TipoEstado.TODOS, '2022-01-01', fecha(new Date()),
      '08:00', '16:30', this.loginService.usuario.idusuario);
    this.pagina = 0;
    this.cargando = false;
    this.getAllTipoPermisos();
    this.getFilePersonalUsurario(this.loginService.usuario.idusuario);
    this.getAllPermisosUsuario(this.parametrosBusqueda);
    this.motivo = '';
    this.pFechas = true;
    this.detallePermiso = {};
    this.parametrosReporte = new ParametrosReporte();
    this.cargandoReporte = false;
    this.smsHoras = '';
  }

  obtenerFechasPermitidas() {
    // debugger
    let diasParaHabilitar = 0;
    let fechaHabilitada: NgbDate;
    const diaSemana = getDiaSemana({
      year: this.valorFechaInicioModal.year,
      month: this.valorFechaInicioModal.month,
      day: this.valorFechaInicioModal.day
    }, this.calendar);
    const totalDiasMes = getTotalDiasMes(new NgbDate(this.valorFechaInicioModal.year, this.valorFechaInicioModal.month, 0));
    const totalDiasSemana = 7;
    const diasRestantesSemana = totalDiasSemana - diaSemana;
    const diasNoHabiles = 2;
    const diasDisponibles = diasRestantesSemana - diasNoHabiles;
    const diasSolicitados = this.tipoPermiso.cantidadMaxima;

    if (diasSolicitados > diasDisponibles + 1) {
      diasParaHabilitar = diasSolicitados + diasNoHabiles;
    } else {
      diasParaHabilitar = diasSolicitados;
    }
    if (this.valorFechaInicioModal.day + diasParaHabilitar >= totalDiasMes) {
      this.valorFechaTerminoModal.year = this.valorFechaInicioModal.year;
      this.valorFechaTerminoModal.month = this.valorFechaInicioModal.month + 1;
      this.valorFechaTerminoModal.day = (diasParaHabilitar + this.valorFechaInicioModal.day) - totalDiasMes;
      this.valorFechaTerminoModal.year = this.valorFechaInicioModal.year;
      fechaHabilitada = new NgbDate(
        this.valorFechaInicioModal.year,
        this.valorFechaTerminoModal.month,
        this.valorFechaTerminoModal.day
      );
    } else {
      this.valorFechaTerminoModal.year = this.valorFechaInicioModal.year;
      this.valorFechaTerminoModal.month = this.valorFechaInicioModal.month;
      this.valorFechaTerminoModal.day = this.valorFechaInicioModal.day + diasParaHabilitar - 1;
      fechaHabilitada = new NgbDate(
        this.valorFechaInicioModal.year,
        this.valorFechaInicioModal.month,
        this.valorFechaTerminoModal.day
      );
    }

    this.minDateFin = getCongiguracionCalendario(this.valorFechaInicioModal).minDate;
    this.valorFechaTerminoModal = this.valorFechaInicioModal;
    /*this.isDisabledInicio = desabilitarFechas((date: NgbDate) => {
      // deshabilita los fines de semana, los dias anteriores a la fecha actual solo del mes actual
      return this.calendar.getWeekday(date) >= 6
        || date.day < this.dateSelect.day && date.month === this.dateSelect.month
        || date.month < this.dateSelect.month && date.year === this.valorFechaInicioModal.year;
    });*/
    this.isDisabledFin = desabilitarFechas((date: NgbDate) => {
      // deshabilita los fines de semana, los dias anteriores a la fecha actual solo del mes actual
      // y los dias posteriores a las fechas permitidas
      return this.calendar.getWeekday(date) >= 6
        || date.day < this.valorFechaInicioModal.day
        && date.before(this.valorFechaInicioModal)
        || date.after(fechaHabilitada);
    });
  }




  // Obtener el file personal del usuario logueado
  getFilePersonalUsurario(idUsuario: number) {
    this.filePersonalService.getFilePersonalUsuario(idUsuario).subscribe((data: FilePersonal) => {
      this.filepersonal = data[0];
    });
  }

  // Recupera todos los tipos de permisos
  getAllTipoPermisos() {
    this.tipoPermisoService.getAllTipoPermisos().subscribe((data: TipoPermiso[]) => {
      this.tipoPermisos = data; // .filter(tipo => tipo.estado === true); // solo con estado true
    });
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

  cambioPagina(event) {
    this.pagina = event - 1;
    this.getAllPermisosUsuario(this.parametrosBusqueda);
  }

  buscarRegistros(parametros: ParametrosBusquesdaPermisos) {
   this.getAllPermisosUsuario(parametros);
  }

  vaciarCampos() {
    this.parametrosBusqueda.estado = TipoEstado.TODOS;
    this.parametrosBusqueda.fechaInicio = '2022-01-01';
    this.parametrosBusqueda.fechaFin = fecha(new Date());
    this.parametrosBusqueda.horaInicio = '08:00';
    this.parametrosBusqueda.horaFin = '16:30';

    this.getAllPermisosUsuario(this.parametrosBusqueda);
  }

  validarDatos(disparador) {
    /*const fechaHoy = new Date();
    const fecha1 = new Date(this.valorFechaInicioModal);
    const fecha2 = new Date(this.valorFechaTerminoModal);*/
    let auxHoraTermino = [];
    let auxHoraInicio = [];
    this.mensajesError = [];
    /*if (disparador === 'fechaInicio') {
      if (fecha1.getDay() > 4) { // días hábiles
        this.mensajesError['dias_habiles'] = mensajes['dias_habiles'];
        this.valorFechaInicioModal = undefined;
        swal.fire('Solo días hábiles', mensajes['dias_habiles'], 'error');
      } else if (fecha1.getTime() < fechaHoy.getTime() - (24 * 60 * 60 * 1000) ) { // fecha elegida no sea anterior a la fecha actual
        this.valorFechaInicioModal = undefined;
        swal.fire('Fecha de inicio', mensajes['fecha_inicio'].anterior, 'error');
        this.mensajesError['fecha_inicio'] = mensajes['fecha_inicio'].anterior;
      }
    }
    if (disparador === 'fechaTermino') {
      if (fecha2.getDay() > 4) { // días hábiles
        this.mensajesError['dias_habiles'] = mensajes['dias_habiles'];
        this.valorFechaTerminoModal = undefined;
        swal.fire('Solo días hábiles', mensajes['dias_habiles'], 'error');
      }  else if (fecha2.getDate() < fecha1.getDate()) { // fecha_fin elegida no sea anterior a la fecha_inicio
        this.valorFechaTerminoModal = undefined;
        swal.fire('Fecha fin', mensajes['fecha_fin'].anterior, 'error');
        this.mensajesError['fecha_fin'] = mensajes['fecha_fin'].anterior;
      } else {
        if (fecha1.getDay() === 4) {
          const dias = (fecha2.getDate() - fecha1.getDate()) - 2;
          console.log('dias-if:', dias);
          if (dias > this.tipoPermiso.cantidadMaxima) {
            this.valorFechaTerminoModal = undefined;
            swal.fire('Fecha fin', mensajes['fecha_fin'].fecha_maxima, 'error');
            this.mensajesError['fecha_fin'] = mensajes['fecha_fin'].fecha_maxima;
          }
        } else {
          const dias = ((fecha2.getDate() + 1) - (fecha1.getDate() + 1));
          console.log('dias-else:', {fechafin: fecha2.getDate() + 1, fechaini: fecha1.getDate() + 1, dias});
          if (dias > this.tipoPermiso.cantidadMaxima) {
            this.valorFechaTerminoModal = undefined;
            swal.fire('Fecha fin', mensajes['fecha_fin'].fecha_maxima, 'error');
            this.mensajesError['fecha_fin'] = mensajes['fecha_fin'].fecha_maxima;
          }
        }
      }
    }*/
    if (disparador === 'horaInicio') {
      // auxHoraInicio = this.valorHoraInicioModal.split(':');
      /*const horaInicio = this.valorHoraInicioModal;
      console.log('horaInicio', horaInicio);*/
    }
    if (disparador === 'horaTermino') {
      auxHoraTermino = this.valorHoraTerminoModal.split(':');
      auxHoraInicio = this.valorHoraInicioModal.split(':');
      const horas = parseInt(auxHoraTermino[0], 0) - parseInt(auxHoraInicio[0], 0);
      if (horas === this.tipoPermiso.cantidadMaxima) {
        if (parseInt(auxHoraTermino[1], 0) > 0) {
          this.mensajesError['hora_termino'] = mensajes['hora_termino'].hora_maxima;
          swal.fire('Horas permitidas', mensajes['hora_termino'].hora_maxima, 'error');
          this.valorHoraTerminoModal = undefined;
        } else {
          if (horas > this.tipoPermiso.cantidadMaxima) {
            this.mensajesError['hora_termino'] = mensajes['hora_termino'].hora_maxima;
            swal.fire('Horas permitidas', mensajes['hora_termino'].hora_maxima, 'error');
            this.valorHoraTerminoModal = undefined;
          }
        }
      } else if (horas > this.tipoPermiso.cantidadMaxima) {
        this.mensajesError['hora_termino'] = mensajes['hora_termino'].hora_maxima;
        swal.fire('Horas permitidas', mensajes['hora_termino'].hora_maxima, 'error');
        this.valorHoraTerminoModal = undefined;
      }
    }
  }

  guardarPermiso(tipoPermiso: TipoPermiso) {
    const fechaIni: Date = tipoPermiso.unidadTiempo === 'DIAS' ? new Date(Date.parse(formatdatepicker(this.valorFechaInicioModal))) : new Date(Date.parse(formatdatepicker(this.valorFechaSolicitudHora)));
    const fechaFin: Date = tipoPermiso.unidadTiempo === 'DIAS' ?  new Date(Date.parse(formatdatepicker(this.valorFechaTerminoModal))) : new Date(Date.parse(formatdatepicker(this.valorFechaSolicitudHora)));
    const dataEnviar: Permiso = {
      idpermiso: 0,
      concepto: this.tipoPermiso.tipoPermiso,
      motivo: this.motivo,
      fechaInicio: fechaIni,
      fechaTermino: fechaFin,
      horaInicio: this.valorHoraInicioModal,
      horaTermino: this.valorHoraTerminoModal,
      estadoJustificacion: 'SOLICITADO',
      filePersonal: this.filepersonal,
      tipoPermiso: this.tipoPermiso,
      fechaSolicitud: undefined,
      idJustificacion: null
    };
    this.permisoService.createPermiso(dataEnviar).subscribe((data: Permiso) => {
      swal.fire({
        title: 'Nuevo Registro',
        html: `<b>Permiso</b>: Se ha creado correctamente en la Base de Datos`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.close();
        this.getAllPermisosUsuario(this.parametrosBusqueda);
      });
    }, e => {
      swal.fire('Horas permitidas', mensajes['hora_termino'].hora_maxima, 'error');
    });
  }

  editarPermiso(tipoPermiso: TipoPermiso) {
    const fechaIni: Date = tipoPermiso.unidadTiempo === 'DIAS' ? new Date(Date.parse(formatdatepicker(this.valorFechaInicioModal))) : new Date(Date.parse(formatdatepicker(this.valorFechaSolicitudHora)));
    const fechaFin: Date = tipoPermiso.unidadTiempo === 'DIAS' ?  new Date(Date.parse(formatdatepicker(this.valorFechaTerminoModal))) : new Date(Date.parse(formatdatepicker(this.valorFechaSolicitudHora)));
    const dataEnviar: Permiso = {
      idpermiso: 0,
      concepto: this.tipoPermiso.tipoPermiso,
      motivo: this.motivo,
      fechaInicio: fechaIni,
      fechaTermino: fechaFin,
      horaInicio: this.valorHoraInicioModal,
      horaTermino: this.valorHoraTerminoModal,
      estadoJustificacion: 'SOLICITADO',
      filePersonal: this.filepersonal,
      tipoPermiso: this.tipoPermiso,
      fechaSolicitud: this.fechaSolicitud,
      idJustificacion: this.idJustificacion
    };
    this.permisoService.updatePermiso(dataEnviar).subscribe((data: Permiso) => {
      swal.fire({
        title: 'Editar Registro',
        html: `<b>Permiso</b>: Se ha actualizado correctamente en la Base de Datos`,
        icon: 'success',
        confirmButtonColor: '#3085d6',
        confirmButtonText: 'Si'
      }).then(() => {
        this.close();
        this.getAllPermisosUsuario(this.parametrosBusqueda);
      });
    }, e => {
      swal.fire('Horas permitidas', mensajes['hora_termino'].hora_maxima, 'error');
    });
  }

  eliminarPermiso(id: number) {
    swal.fire({
      title: 'Esta seguro?',
      text: '¡No podrás revertir esto!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#00acac',
      cancelButtonColor: '#d33',
      confirmButtonText: 'Si, eliminalo!'
    }).then((result) => {
      if (result.value) {
        this.permisoService.deletePermiso(id).subscribe((data) => {
          swal.fire('Eliminado!', `${data.mensaje}`, 'success');
          this.getAllPermisosUsuario(this.parametrosBusqueda);
        });
      }
    });
  }

  cambiar(uniTiempo: string) {
    // this.obtenerFechasPermitidas();
    const hoy = new Date();

    this.valorFechaInicioModal = getFechaInicio(this.calendar);
    this.valorFechaSolicitudHora = getFechaInicio(this.calendar);
    this.valorFechaTerminoModal = new NgbDate(hoy.getFullYear(), hoy.getMonth() + 1, hoy.getDate() + 1);

    if (uniTiempo === 'DIAS') {
      this.obtenerFechasPermitidas();
      this.valorHoraInicioModal = undefined;
      this.valorHoraTerminoModal = undefined;
      this.valorFechaSolicitudHora = undefined;
    } else {
      this.valorFechaInicioModal = undefined;
      this.valorFechaTerminoModal = undefined;
      this.valorFechaSolicitudHora = getFechaInicio(this.calendar);
      this.valorHoraInicioModal = undefined;
      this.valorHoraTerminoModal = undefined;
      this.motivo = '';
      this.validarHorasAcumuladas();
    }

    this.isDisabledFechaHora = desabilitarFechas((date: NgbDate) => {
      // deshabilita los fines de semana, los dias anteriores a la fecha actual solo del mes actual
      return this.calendar.getWeekday(date) >= 6;
    });

  }

  amPermisos(permiso: Permiso, am, tipoPermiso: TipoPermiso) {
    this.ngModal.open(am, this.modalOptions);
    if (permiso !== undefined) {
      this.titulo = 'Editar solicitud de permiso';
      this.permiso = permiso;
      this.tipoPermiso = permiso.tipoPermiso;
      const fechaIni = permiso.fechaInicio !== null ? new Date(permiso.fechaInicio) : undefined;
      const fechaTer = permiso.fechaTermino !== null ? new Date(permiso.fechaTermino) : undefined;
      const fechaHoraSolicitud = tipoPermiso.unidadTiempo === 'HORAS' ? new Date(permiso.fechaInicio) : undefined;
      this.valorFechaInicioModal = fechaIni !== undefined ? new NgbDate(fechaIni.getFullYear(), fechaIni.getMonth() + 1 , fechaIni.getDate() + 1) : undefined;
      this.valorFechaTerminoModal = fechaTer !== undefined ? new NgbDate(fechaTer.getFullYear(), fechaTer.getMonth() + 1, fechaTer.getDate() + 1) : undefined;
      this.valorFechaSolicitudHora = fechaHoraSolicitud !== undefined ? new NgbDate(fechaIni.getFullYear(), fechaIni.getMonth() + 1 , fechaIni.getDate() + 1) : undefined;
      this.valorHoraInicioModal = permiso.horaInicio;
      this.valorHoraTerminoModal = permiso.horaTermino;
      this.idJustificacion = permiso.idJustificacion;
      this.fechaSolicitud = permiso.fechaSolicitud;
      this.motivo =  permiso.motivo;
      this.nuevo = false;
      // tslint:disable-next-line:no-unused-expression
      tipoPermiso.unidadTiempo === 'HORAS' && this.validarHorasAcumuladas();
    } else {

      this.nuevo = true;
      this.titulo = 'Nuevo solicitud de permiso';
      this.permiso = undefined;
      this.tipoPermiso = undefined;
      this.valorFechaInicioModal = undefined;
      this.valorFechaTerminoModal = undefined;
      this.valorHoraInicioModal = undefined;
      this.valorHoraTerminoModal = undefined;
      this.idJustificacion = undefined;
      this.fechaSolicitud = undefined;
      this.motivo =  '';

    }
  }

  verDetalle(permiso: Permiso, detalle) {
    this.ngModal.open(detalle, this.modalOptionsDetalle);
    const { filePersonal } = permiso;
    let datos: RevisionPermiso = new RevisionPermiso();
    this.revisionPermisoService.findByIdJustificacion(permiso.idJustificacion).subscribe((data: RevisionPermiso) => {
      datos = data;
      this.detallePermiso = {
        solicitante: filePersonal['empleado'].nombres + ' ' + filePersonal['empleado'].primerApellido + ' ' + filePersonal['empleado'].segundoApellido,
        usuarioSolicitante: this.loginService.usuario.usuario,
        tipoPermiso: permiso.tipoPermiso.tipoPermiso,
        fechaSolicitud: permiso.fechaSolicitud,
        fechaInicio: permiso.fechaInicio,
        fechaFin: permiso.fechaTermino,
        horaInicio: permiso.horaInicio,
        horaFin: permiso.horaTermino,
        periodo: permiso.tipoPermiso.unidadTiempo,
        revisor: datos.personaRevisora.nombres + ' ' + datos.personaRevisora.primerApellido + ' ' + datos.personaRevisora.segundoApellido,
        usuarioRevisor: datos.usuarioCreacion,
        fechaRevision: datos.fechaCreacion,
        observacion: datos.observacionSuperior
      };
    }, error => {
      console.error('ocurrio un error:', error.message);
    });

  }

  openModalReporte(idJustificacion: number, tipo: string, reportePermiso) {
    this.cargandoReporte = true;
    this.ngModal.open(reportePermiso, this.modalOptionsReporte);
    this.getCargarReporte(idJustificacion, tipo);
  }
  getCargarReporte(idJustificacion: number, tipo: string) {
    this.parametrosReporte.id_justificacion = idJustificacion;
    this.parametrosReporte.tipo = tipo;
    this.permisoService.getReporteSolicitudPermiso(this.parametrosReporte).pipe(
      catchError(e => {
        swal.fire('Error al Obtener el Reporte', e.error.mensaje, 'error');
        return throwError(e);
      })
    ).subscribe(data => {
      this.cargandoReporte = false;
      const file = new Blob([data], {type: 'application/' + this.parametrosReporte.tipo});
      this.reporteUrl = window.URL.createObjectURL(file);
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
      reporte.download = 'SolicitudPermiso.' + this.parametrosReporte.tipo;
      reporte.click();
    }

  }

  close(): void {
    this.ngModal.dismissAll();
  }

  compararTipoPermiso(o1: TipoPermiso, o2: TipoPermiso): boolean {
    return o1 === null || o2 === null || o1 === undefined || o2 === undefined
      ? false
      : o1.idLimitePermitido === o2.idLimitePermitido;
  }

  validarHorasAcumuladas() {
    this.permisoService.getPermisosAnteriores(this.filepersonal.idFilePersonal, this.tipoPermiso.idLimitePermitido, this.valorFechaSolicitudHora.month).subscribe((data: PermisoHorasDto[]) => {
      const diff = calcularHorasAcumuladas(data);
      if (diff >= this.tipoPermiso.cantidadMaxima * 60) {
        this.smsHoras = 'Limite de horas permitidas superado para el mes solicitado';
        this.isDisabledHoras = true;
      } else {
        this.smsHoras = '';
        this.isDisabledHoras = false;
      }
    });
  }
}
