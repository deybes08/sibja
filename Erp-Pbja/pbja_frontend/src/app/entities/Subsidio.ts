import { Embarazo } from "./Embarazo";

export class Subsidio{
    idSubsidio: number;
    fechaHabilitacion: Date;
    fechaConclusion: Date;
    estado: boolean;
    
    embarazo: Embarazo;
}