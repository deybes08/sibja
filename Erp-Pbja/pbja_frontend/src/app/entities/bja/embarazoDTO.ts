import { BeneficiarioCondicion } from "./beneficiarioCondicion";
import { Inscripcion } from "./inscripcion";
import { TipoEmbarazo } from "./tipoEmbarazo";

export class EmbarazoDTO extends Inscripcion{
    numeroEmbarazo: number;
    fechaUltimaMenstruacion: string;
    fechaUltimoParto: string;
    aro: boolean;
    talla: number;

    tipoEmbarazo: TipoEmbarazo;
    beneficiarioCondicion: BeneficiarioCondicion;

    idPersona: number;
    idCorresponsabilidad: number;
    fechaControl: string;
    diagnostico:string;
    idTipoEdadGestacional:number;
}