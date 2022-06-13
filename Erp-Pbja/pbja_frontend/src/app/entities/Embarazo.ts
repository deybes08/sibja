import { Gestante } from "./Gestante";
import { Inscripcion } from "./Inscripcion";
import { TipoEmbarazo } from "./TipoEmbarazo";

export class Embarazo extends Inscripcion{
    numeroEmbarazo: number;
    fechaUltimaMenstruacion: Date;
    fechaUltimoParto: Date;
    aro: Date;

    gestante: Gestante;
    tipoEmbarazo: TipoEmbarazo;
}