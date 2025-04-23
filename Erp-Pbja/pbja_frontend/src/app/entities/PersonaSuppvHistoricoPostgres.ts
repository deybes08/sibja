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

    // TODO Auditoria persona postgres frontend 
    estadoRegistro: boolean;
    usuarioCreacion: string;
    fechaCreacion: Date;
    hostCreacion: string;
    usuarioModificacion: string;
    fechaModificacion: Date;
    hostModificacion: string;
}