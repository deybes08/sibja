import { DetalleFormularioSuppvVerificadoDTO } from "./detalleFormularioSuppvVerificadoDTO";

export class FormulariosSuppvVerificadosDTO {

    nroFormulario : number;
    nroEmbarazo : number;
    fum : string;
    departamento : string;
    provincia : string;
    municipio : string;
    idSubsidio : number;
    detalleFormulario : DetalleFormularioSuppvVerificadoDTO[] = [];

}