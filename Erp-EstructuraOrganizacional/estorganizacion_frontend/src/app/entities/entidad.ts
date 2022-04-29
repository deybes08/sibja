import { Categoria } from './categoria';
import { DireccionAdministrativa } from './direccionadministrativa';

export class Entidad {
    identidad:               number;
    codigo:                  string;
    descripcion:             string;
    sigla:                   string;
    estadoRegistro:          boolean;
    usuarioCreacion:         string;
    fechaCreacion:           Date;
    hostCreacion:            string;    
    direccionadministrativa: DireccionAdministrativa[];    
    categoria:              Categoria[];    
}