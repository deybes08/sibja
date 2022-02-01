import { Rol } from './rol';

export class Permiso {

    idpermiso:number;
    nombre:string;
    descripcion:string;
    observacion:string;

    rols:Rol[] = [];
}