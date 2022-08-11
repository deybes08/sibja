import { Embarazo } from "./Embarazo";

export class Subsidio{
    idSubsidio: number;
    fechaHabilitacion: string;
    fechaConclusion: Date;
    estado: boolean;
    
    embarazo: Embarazo;
}