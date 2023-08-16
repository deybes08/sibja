import { Permiso } from './permiso';
import { Persona } from './persona';

export class Usuario{

    idusuario:number;
    persona: Persona;
    usuario:string;
    clave:string;
    activo:Boolean;
    fecharegistro:Date

    permisos:Permiso[] = [];

    tipoPersonal: String;
    oficina: String;
    infraestructura: String;
    sistemas = [];
}