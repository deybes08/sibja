import { DetalleFormularioSuppvVerificadoDTO } from "./detalleFormularioSuppvVerificadoDTO";

export class FormulariosSuppvVerificadosDTO {

    nroFormulario : number;
    embarazo : number;
    fum : string;
    departamento : string;
    municipio : string;
    tipoArea : string;
    detalleFormulario : DetalleFormularioSuppvVerificadoDTO[];

}