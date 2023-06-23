import { Embarazo } from "../bja/embarazo";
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
    motivo:string;
}