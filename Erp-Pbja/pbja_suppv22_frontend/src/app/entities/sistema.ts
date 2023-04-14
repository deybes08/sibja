import { Rol } from './rol';

export class Sistema {

    idsistema: number;
    activo: boolean;
    descripcion:string;
    icono: string;
    nombre: string;    
    registeredRedirectUri:string;
    sigla: string;
    fecharegistro: Date;

    rols:Rol[] = [];
}
