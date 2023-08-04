import { Parametricas } from "../parametricas";
import { TipoEdadGestacional } from "./TipoEdadGestacional";

export class EdadGestacional extends Parametricas{

    semanaInicial: number;
    semanaFinal: number;
    diasInicial:number;
    diasFinal: number;
    tipoEdadGestacional: TipoEdadGestacional;
}