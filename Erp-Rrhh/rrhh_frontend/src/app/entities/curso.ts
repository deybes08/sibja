import { FilePersonal } from './filepersonal';
import { Institucion } from './institucion';

export class Curso {

    idCurso: number;
    tematica: string;
    tipoCurso: string;
    tipoParticipacion: string;
    estado: string;
    fechaRealizada: Date;

    institucion: Institucion;
    filePersonal: FilePersonal;
}