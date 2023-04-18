export class ParametrosBusquedaAutorizarPermisos {
  estado: TipoEstado;
  fechaInicio: string;
  fechaFin: string;
  horaInicio: string;
  horaFin: string;
  idusuario: number;
  valor: string;

  constructor(
    _estado: TipoEstado,
    _fechaInicio: string,
    _fechaFin: string,
    _horaInicio: string,
    _horaFin: string,
    _idusuario: number,
    _valor: string
  ) {
    this.estado = _estado;
    this.fechaInicio = _fechaInicio;
    this.fechaFin = _fechaFin;
    this.horaInicio = _horaInicio;
    this.horaFin = _horaFin;
    this.idusuario = _idusuario;
    this.valor = _valor;
  }
}

export enum TipoEstado {
  TODOS = 'TODOS',
  SOLICITADO = 'SOLICITADO',
  PENDIENTE = 'PENDIENTE',
  AUTORIZADO = 'AUTORIZADO',
  APROBADO = 'APROBADO',
  NO_APROBADO = 'NO APROBADO',
  NO_AUTORIZADO = 'NO_AUTORIZADO'
}
