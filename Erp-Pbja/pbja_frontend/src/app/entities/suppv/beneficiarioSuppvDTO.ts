import { FormulariosSuppvDTO } from "./formulariosSuppvDTO";

export class BeneficiarioSuppvDTO {

    id : number;
    documentoIdentidad : string;
    fechaNacimiento : Date;
    embarazos: number;
    formulariosPendientes: string;
    idestablecimiento: number;
    codigo: string;
    formularios : FormularioSuppvDTO [];
    establecimiento: string;


}