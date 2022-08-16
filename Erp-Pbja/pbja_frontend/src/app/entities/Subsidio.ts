import { Embarazo } from "./Embarazo";

export class Subsidio{
    idSubsidio: number;
    fechaHabilitacion: string;
    fechaConclusion: Date;
    estado: boolean;
    idCorresponsabilidadMigrado: number;
    
    embarazo: Embarazo;
}