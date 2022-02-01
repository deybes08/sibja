import { CentroFormacion } from './centroformacion';
import { FilePersonal } from './filepersonal';

export class Titulo {

    idTitulo: number;
    titulo: string;
    numerotitulo: string;
    fechaobtenida: Date;
    gradoestudio: string;
    pdf: string;
    estado: string;

    filePersonal: FilePersonal;
    centroFormacion: CentroFormacion;
}