import {FilePersonal} from './filepersonal';

export class Justificacion {

  idJustificacion: number;
  fechaSolicitud: Date;
  fechaInicio: Date;
  fechaTermino: Date;
  estadoJustificacion: string;
  nroFormulario?: string;

  filePersonal: FilePersonal;

}
