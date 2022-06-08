import { Gestion } from "./gestion";
import { Requisito } from "./requisito";

export class DetalleRequisito {

    idDetalleRequisito: number;
    estado: boolean;

    requisito: Requisito;
    gestion: Gestion;
}