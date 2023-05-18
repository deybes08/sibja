import { FormularioSuppvDTO } from "./formularioSuppvDTO";

export class BeneficiarioSuppvDTO {

    idMadre : number;
    nombreCompleto : string;
    documentoIdentidad : string;
    embarazos: number;
    formulariosPendientes: string;
    idestablecimiento: number;
    codigo: string;
    formularios : FormularioSuppvDTO [];


}