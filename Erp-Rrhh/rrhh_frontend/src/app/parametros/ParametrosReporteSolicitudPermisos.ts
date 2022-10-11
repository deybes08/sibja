import {TipoEstado} from './ParametrosBusquedaAutorizarPermisos';

export class ParametrosReporteSolicitudPermisos {
  estado: TipoEstado;
  fecha_inicio: string;
  fecha_fin: string;
  tipo: string;
  usuario: string;

  constructor(
    _estado: TipoEstado,
    _fecha_inicio: string,
    _fecha_fin: string,
    _tipo: string,
    _usuario: string
  ) {
    this.estado = _estado;
    this.fecha_inicio = _fecha_inicio;
    this.fecha_fin = _fecha_fin;
    this.tipo = _tipo;
    this.usuario = _usuario;
  }
}


