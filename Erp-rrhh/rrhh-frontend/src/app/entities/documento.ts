import { FilePersonal } from './filepersonal';
import { Requisito } from './requisito';

export class Documento {

    idDocumento: number;
    observacion: string;
    fechaRegistro: Date;
    estado: string;

    filePersonal: FilePersonal;
    requisito: Requisito;
}