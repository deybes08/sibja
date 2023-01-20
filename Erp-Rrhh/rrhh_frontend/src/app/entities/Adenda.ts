import { Contrato } from "./contrato";

export class Adenda {

    idAdenda: number;
    fechaInicio: Date;
    fechaFin: Date;
    fechaRegistro: Date;
    nroContratoAdenda: string;
    estado: boolean;

    contrato: Contrato;
}