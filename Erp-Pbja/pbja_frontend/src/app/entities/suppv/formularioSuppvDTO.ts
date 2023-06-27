import { DetalleFormularioSuppvDTO } from "./detalleFormularioSuppvDTO";

export class FormularioSuppvDTO {

    idSuppv: number;
    nroFormulario: number;
    nroEmbarazo: number;
    fum : Date;
    centroSalud  : string;
    medico : string;
    saneado : string;
    detalleFormulario : DetalleFormularioSuppvDTO[];
}