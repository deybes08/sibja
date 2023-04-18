import { DetalleFormularioSuppvDTO } from "./detalleFormularioSuppvDTO";

export class FormulariosSuppvDTO {

    nroFormulario: number;
    nroEmbarazo: number;
    fum : string;
    establecimiento  : string;
    medico : string;
    detalleFormulario : DetalleFormularioSuppvDTO[];
}