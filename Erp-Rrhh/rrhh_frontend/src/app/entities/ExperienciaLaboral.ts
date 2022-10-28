import {Institucion} from './institucion';
import {FilePersonal} from './filepersonal';

export class ExperienciaLaboral {

  idExperienciaLaboral?: number;
  nombreCargo: string;
  fechaInicio: Date;
  fechaConclusion: Date;
  duracionContrato: number;
  folio: string;
  descripcion: string;
  institucion: Institucion;
  filePersonal: FilePersonal;

}
