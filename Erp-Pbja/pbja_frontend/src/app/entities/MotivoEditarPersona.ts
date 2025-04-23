import { Persona } from "./persona";
import { PersonaSuppvHistoricoPostgres } from "./PersonaSuppvHistoricoPostgres";

export class MotivoEditarPersona {
    
    idEdicionPersona: number;
    motivo: string;
    persona: PersonaSuppvHistoricoPostgres;

    // TODO Auditoria persona postgres frontend
    estadoRegistro: boolean;
    usuarioCreacion: string;
    fechaCreacion: Date;
    hostCreacion: string;

    usuarioModificacion: string;
    fechaModificacion: Date;
    hostModificacion: string;
}