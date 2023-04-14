import { Contrato } from "./contrato";
import { TipoAdenda } from "./TipoAdenda";

export class Adenda {

    idAdenda: number;
    fechaInicio: Date;
    fechaFin: Date;
    fechaRegistro: Date;
    nroContratoAdenda: string;
    estado: boolean;
    fechaVigencia: Date;
    fechaRecindir: Date;
    motivoRecindir: string;

    contrato: Contrato;
    tipoAdenda: TipoAdenda;
}