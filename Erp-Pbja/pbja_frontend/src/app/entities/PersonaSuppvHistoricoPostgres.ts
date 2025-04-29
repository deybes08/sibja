import { Municipio } from "./municipio";

export class PersonaSuppvHistoricoPostgres {

    id: number;
    documentoIdentidad: string;; 
    primerNombre: string;  
    segundoNombre: string; 
    tercerNombre: string; 
    primerApellido: string; 
    segundoApellido: string; 
    tercerApellido: string; 
    fechaNacimiento: Date;
    condicion: string;

    municipio: Municipio;
    // TODO Auditoria persona postgres frontend 
    estadoRegistro: boolean;
    usuarioCreacion: string;
    fechaCreacion: Date;
    hostCreacion: string;
    usuarioModificacion: string;
    fechaModificacion: Date;
    hostModificacion: string;
}