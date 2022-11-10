import { Justificacion } from './Justificacion';

export class PermisoEspecial extends Justificacion {
    
    fecha:Date;
    cantidadHoras:Number;
    completado: Boolean;
    hr: string;
    cite:string;
    observacion:string;
}