import { DetalleFormularioSuppvVerificadoDTO } from "./detalleFormularioSuppvVerificadoDTO";

export class FormulariosSuppvVerificadosDTO {

    nroFormulario : number;
    nroEmbarazo : number;
    fum : string;
    departamento : string;
    municipio : string;
    tipoArea : string;
    idSubsidio : number;
    detalleFormulario : DetalleFormularioSuppvVerificadoDTO[] = [];

}