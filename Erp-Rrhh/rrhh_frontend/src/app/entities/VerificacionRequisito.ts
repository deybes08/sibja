import { DetalleRequisito } from "./DetalleRequisito";
import { FilePersonal } from "./filepersonal";
import { Gestion } from "./gestion";

export class VerificacionRequisito {

    idVerificacionRequisito: number;
    estado: boolean;

    detalleRequisito: DetalleRequisito;
    filePersonal: FilePersonal;
    gestion: Gestion;
}