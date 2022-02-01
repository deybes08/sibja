import { DireccionAdministrativa } from './direccionadministrativa';

export class Entidad {
    identidad:               number;
    codigo:                  string;
    descripcion:             string;
    estadoRegistro:          boolean;
    usuarioCreacion:         string;
    fechaCreacion:           Date;
    hostCreacion:            string;    
    direccionadministrativa: DireccionAdministrativa[];
}