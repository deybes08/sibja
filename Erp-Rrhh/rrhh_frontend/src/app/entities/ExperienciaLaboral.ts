import {Institucion} from './institucion';
import {FilePersonal} from './filepersonal';
import {ReferenciaPersonal} from './ReferenciaPersonal';

export class ExperienciaLaboral {

  idExperienciaLaboral?: number;
  nombreCargo: string;
  fechaInicio: Date;
  fechaConclusion: Date;
  duracionContrato: number;
  folio: string;
  descripcion: string;
  rutaResplado?: string;
  institucion: Institucion;
  filePersonal: FilePersonal;
  referenciaPersonal?: ReferenciaPersonal;

}
