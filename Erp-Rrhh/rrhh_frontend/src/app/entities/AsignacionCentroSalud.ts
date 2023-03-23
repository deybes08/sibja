import { CentroSalud } from "./centro-salud";
import { DocumentoAsignacion } from "./DocumentoAsignacion";

export class AsignacionCentroSalud {

    idAsignacionCentrosalud: number;
    activo: Boolean;

    centroSalud: CentroSalud;

    documentoAsignacion: DocumentoAsignacion;

    /********************AUDITORIA********************************/
    estadoRegistro: Boolean;    
    usuarioCreacion: string;
    fechaCreacion: Date;
    hostCreacion: string;
    
    usuarioModificacion: string;    
    fechaModificacion: Date;    
    hostModificacion: string;
}