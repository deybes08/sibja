import { Embarazo } from "./Embarazo";
import { TipoArea } from "./TipoArea";

export class Subsidio{
    idSubsidio: number;
    fechaHabilitacion: string;
    fechaConclusion: string;
    estado: boolean;
    subsidioCompleto: boolean;
    idCorresponsabilidadMigrado: number;
    idMadreSuppvMigrado: number;
    
    embarazo: Embarazo;
    tipoArea: TipoArea;
}