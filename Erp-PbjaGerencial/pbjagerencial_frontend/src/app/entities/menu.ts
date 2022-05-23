import { Sistema } from './sistema';
import { SubMenu } from './submenu';

export class Menu {
    idmenu: number;
    icon: string; 
    title: string; 
    caret: boolean;
    estado: boolean;
    descripcion: string; 
    fecharegistro: Date;
    submenu: SubMenu[];
    sistema: Sistema;
}
