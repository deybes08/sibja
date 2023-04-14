import { BeneficiarioCondicion } from "./beneficiarioCondicion";
import { Inscripcion } from "./inscripcion";
import { TipoEmbarazo } from "./tipoEmbarazo";

export class Embarazo extends Inscripcion{
    numeroEmbarazo: number;
    fechaUltimaMenstruacion: string;
    fechaUltimoParto: string;
    aro: boolean;
    talla: number;

    tipoEmbarazo: TipoEmbarazo;
    beneficiarioCondicion: BeneficiarioCondicion;
}