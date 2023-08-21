import { FormularioSuppvDTO } from "./formularioSuppvDTO";

export class BeneficiarioSuppvDTO {

    idMadre : number;
    nombreCompleto : string;
    documentoIdentidad : string;
    fechaNacimiento : Date;
    embarazos: number;
    idestablecimiento: number;
    codigo: string;
    nroPaquete: number;
    formularios : FormularioSuppvDTO [];
    establecimiento: string;


}