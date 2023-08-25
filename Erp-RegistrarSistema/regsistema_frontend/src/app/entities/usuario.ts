import { Persona } from './persona';
import { Permiso } from './permiso';
import { Departamento } from './deparatmento';
import { UsuarioDepartamento } from './usuarioDepartamento';

export class Usuario{

    idusuario:number;
    persona: Persona;
    usuario:string;
    clave:string;
    activo:Boolean;
    fecharegistro:Date

    permisos:Permiso[] = [];

    usuarioDepartamentos: UsuarioDepartamento[] = [];
    
    tipoPersonal: String;
    oficina: String;
    infraestructura: String;
    sistemas = [];
}