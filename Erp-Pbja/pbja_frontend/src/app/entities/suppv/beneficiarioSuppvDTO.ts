import { FormularioSuppvDTO } from "./formularioSuppvDTO";

export class BeneficiarioSuppvDTO {

    idMadre : number;
    nombreCompleto : string;
    documentoIdentidad : string;
    fechaNacimiento : Date;
    embarazos: number;
    formulariosPendientes: string;
    idestablecimiento: number;
    codigo: string;
    formularios : FormularioSuppvDTO [];
    establecimiento: string;


}