import { FilePersonal } from './filepersonal';

export class Cas {

    idCas: number;
    nroTramite: number;
    anio: number;
    dias: number;
    mes: number;
    estado: boolean;
    codigo: string;
    fechaTramite: Date;

    filePersonal: FilePersonal;
}