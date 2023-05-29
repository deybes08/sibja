import { Titular } from '../bja/titular';
import { Subsidio } from './subsidio';


export class AsignacionTitularSuppv {
    idAsignacionTitularSuppv: number;
    subsidio: Subsidio;
    titular: Titular;
    estadoRegistro: boolean;
}