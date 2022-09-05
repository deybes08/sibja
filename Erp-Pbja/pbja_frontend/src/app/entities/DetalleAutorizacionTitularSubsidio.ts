import { CausaAutorizacionSubsidio } from "./CausaAutorizacionSubsidio";
import { Parentesco } from "./parentesco";

export class DetalleAutorizacionTitularSubsidio {
    idDetalleAutorizacionTitularSubsidio: number;
    causaAutorizacionSubsidio: CausaAutorizacionSubsidio;
    parentesco: Parentesco;
    estado: boolean;
}