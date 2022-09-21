export class ParametrosBusquesdaPermisos {
  estado: TipoEstado;
  fechaInicio: string;
  fechaFin: string;
  horaInicio: string;
  horaFin: string;
  idusuario: number;

  constructor(
    _estado: TipoEstado,
    _fechaInicio: string,
    _fechaFin: string,
    _horaInicio: string,
    _horaFin: string,
    _idusuario: number
  ) {
    this.estado = _estado;
    this.fechaInicio = _fechaInicio;
    this.fechaFin = _fechaFin;
    this.horaInicio = _horaInicio;
    this.horaFin = _horaFin;
    this.idusuario = _idusuario;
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
