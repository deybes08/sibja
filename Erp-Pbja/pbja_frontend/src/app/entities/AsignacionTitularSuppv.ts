import { Subsidio } from "./Subsidio";
import { Titular } from "./titular";

export class AsignacionTitularSuppv {
    idAsignacionTitularSuppv: number;
    subsidio: Subsidio;
    titular: Titular;
    estado: boolean;
}