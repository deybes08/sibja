import { AsignacionTitularSuppv } from "./AsignacionTitularSuppv";
import { CausaAutorizacionSubsidio } from "./CausaAutorizacionSubsidio";
import { Parentesco } from "./parentesco";

export class DetalleAutorizacionTitularSubsidio {
    idDetalleAutorizacionTitularSubsidio: number;
    causaAutorizacionSubsidio: CausaAutorizacionSubsidio;
    parentesco: Parentesco;
    asignacionTitularSuppv: AsignacionTitularSuppv;
    estado: boolean;
}