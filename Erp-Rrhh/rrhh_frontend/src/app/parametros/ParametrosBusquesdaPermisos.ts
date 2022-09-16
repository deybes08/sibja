export class ParametrosBusquesdaPermisos {
  estado: TipoEstado;
  fechaInicio: string;
  fechaFin: string;
}

enum TipoEstado {
  SOLICITADO = 'SOLICITADO',
  PENDIENTE = 'PENDIENTE',
  AUTORIZADO = 'AUTORIZADO',
  APROBADO = 'APROBADO',
  NO_APROBADO = 'NO APROBADO',
  NO_AUTORIZADO = 'NO_AUTORIZADO'
}
