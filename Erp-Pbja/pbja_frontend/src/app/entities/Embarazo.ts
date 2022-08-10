import { BeneficiarioCondicion } from "./BeneficiarioCondicion";
import { Gestante } from "./Gestante";
import { Inscripcion } from "./Inscripcion";
import { TipoEmbarazo } from "./TipoEmbarazo";

export class Embarazo extends Inscripcion{
    numeroEmbarazo: number;
    fechaUltimaMenstruacion: string;
    fechaUltimoParto: string;
    aro: boolean;
    talla: number;

    gestante: Gestante;
    tipoEmbarazo: TipoEmbarazo;
    beneficiarioCondicion: BeneficiarioCondicion;
}