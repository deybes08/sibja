import { Embarazo } from "./Embarazo";

export class Subsidio{
    idSubsidio: number;
    fechaHabilitacion: string;
    fechaConclusion: string;
    estado: boolean;
    idCorresponsabilidadMigrado: number;
    
    embarazo: Embarazo;
}