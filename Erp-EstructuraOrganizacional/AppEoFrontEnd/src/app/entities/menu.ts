import { Sistema } from './sistema';
import { SubMenu } from './submenu';

export class Menu {
    idmenu: number;
    icon: string; 
    title: string; 
    url: string;
    caret: boolean;
    descripcion: string; 
    fecharegistro: Date;
    submenu: SubMenu[];
    sistema: Sistema;
}
