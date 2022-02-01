import { Entidad } from './entidad';

export class DireccionAdministrativa {
    idda:                 number;
    codigo:               string;
    descripcion:          string;
    estado_registro:      null;
    usuario_creacion:     string;
    fecha_creacion:       Date;
    host_creacion:        string;
    usuario_modificacion: number;
    fecha_modificacion:   Date;
    host_modificacion:    string;
    entidad:              Entidad;
}