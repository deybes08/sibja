import { SubMenu } from './submenu';
import { Permiso } from './permiso';

export class Rol {

    idrol:number;
    rol:string;
    fecharegistro:Date;
    descripcion:string;
    estado:boolean;
    permiso:Permiso;
    subMenus:SubMenu[]=[];

}