import { Justificacion } from './justificacion';
import { Persona } from './persona';

export class RevisionPermiso  {

	aprobado: Boolean;
	observacionSuperior: String;

    estadoRegistro: Boolean;
    fechaCreacion: Date;
    fechaModificacion: Date;
    hostCreacion: String;
    hostModificacion: String;
    usuarioCreacion: String;
    usuarioModificacion: String;

	justificacion: Justificacion;
    personaRevisora: Persona;

}
