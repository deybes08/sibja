import { FilePersonal } from './filepersonal';
import { Institucion } from './institucion';
import { Modalidad } from './Modalidad';
import { Pais } from './Pais';

export class Curso {

    idCurso: number;
    tematica: string;
    tipoCurso: string;
    tipoParticipacion: string;
    estado: string;
    fechaRealizada: Date;
    rutaResplado: string;

    institucion: Institucion;
    filePersonal: FilePersonal;
    modalidad: Modalidad;
    pais: Pais;
}
