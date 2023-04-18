import { Embarazo } from "../bja/embarazo";
import { TipoArea } from "./tipoArea";


export class Subsidio{
    idSubsidio: number;
    fechaHabilitacion: string;
    fechaConclusion: string;
    estado: boolean;
    subsidioCompleto: boolean;
    idCorresponsabilidadMigrado: number;
    idMadreSuppvMigrado: number;
    
    embarazo: Embarazo;
    numeroFormularioSuppv:string;
    motivoFinalizacion: string;
}