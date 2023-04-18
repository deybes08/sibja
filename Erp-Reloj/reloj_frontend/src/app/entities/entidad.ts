import { DireccionAdministrativa } from './direccionadministrativa';

export interface Entidad {
    identidad:               number;
    codigo:                  string;
    descripcion:             string;
    direccionadministrativa: DireccionAdministrativa[];
}