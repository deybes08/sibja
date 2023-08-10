import { DetalleFormularioSuppvDTO } from "./detalleFormularioSuppvDTO";

export class FormularioSuppvDTO {

    idSuppv: number;
    nroFormulario: number;
    nroEmbarazo: number;
    fum : Date;
    centroSalud  : string;
    medico : string;
    verificado : string;
    detalleFormulario : DetalleFormularioSuppvDTO[];
}