import { FilePersonal } from './filepersonal';
import { Institucion } from './institucion';
import { Pais } from './Pais';

export class Titulo {

    idTitulo: number;
    titulo: string;
    numerotitulo: string;
    fechaobtenida: Date;
    gradoestudio: string;
    pdf: string;
    estado: string;

    filePersonal: FilePersonal;
    institucion: Institucion;
    pais: Pais;
}