import { SubMenu } from './submenu';
import { Permiso } from './Permiso';

export class Rol {

    idrol:number;
    rol:string;
    fecharegistro:Date;
    descripcion:string;
    estado:boolean;
    permiso:Permiso;
    subMenus:SubMenu[]=[];

}
