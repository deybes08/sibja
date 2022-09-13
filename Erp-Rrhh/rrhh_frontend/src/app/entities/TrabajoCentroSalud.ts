import { AsignacionCentroSalud } from "./AsignacionCentroSalud";
import { CentroSalud } from "./centro-salud";

export class TrabajoCentroSalud {

    idTrabajoCentroSalud: number;
    activo: Boolean;

    centroSalud: CentroSalud;

    asignacionCentroSalud: AsignacionCentroSalud;

    /********************AUDITORIA********************************/
    estadoRegistro: Boolean;    
    usuarioCreacion: string;
    fechaCreacion: Date;
    hostCreacion: string;
    
    usuarioModificacion: string;    
    fechaModificacion: Date;    
    hostModificacion: string;
}