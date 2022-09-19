import { Persona } from './persona';
import { Permiso } from './Permiso';

export class Usuario{

    idusuario:number;
    persona: Persona;
    usuario:string;
    clave:string;
    activo:Boolean;
    fecharegistro:Date

    permisos:Permiso[] = [];
}
