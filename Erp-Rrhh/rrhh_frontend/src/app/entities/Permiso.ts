import {TipoPermiso} from './TipoPermiso';
import {Justificacion} from './Justificacion';

export class Permiso extends Justificacion {

  // idpermiso: number;
  horaInicio: string;
  horaTermino: string;
  concepto: string;
  motivo: string;
  tipoPermiso: TipoPermiso;

}
