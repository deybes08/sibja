import { Rol } from './rol';

export class Sistema {
    
    idsistema: number;
    nombre: string;
    descripcion:string;
    icono: string;
    url: string;
    activo: boolean;
    fecharegistro: Date;
    clienteid:string;
    secret:string;
    registeredRedirectUri:string;
    sigla: string;

    rols:Rol[] = [];
}
