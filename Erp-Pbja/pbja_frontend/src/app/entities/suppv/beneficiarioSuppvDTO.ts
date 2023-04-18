import { FormulariosSuppvDTO } from "./formulariosSuppvDTO";

export class BeneficiarioSuppvDTO {

    id : number;
    documentoIdentidad : string;
    nombreCompleto: string;
    nroEmbarazos: number;
    nroFormularios: string;
    idCentroSalud: number;
    formularios : FormulariosSuppvDTO [];


}