import { Actividad } from "../brigadas/actividad";

export class ResponseActividad {
    
    code: string;
    message: string;
    state: string;
    actividad: Actividad[];
}