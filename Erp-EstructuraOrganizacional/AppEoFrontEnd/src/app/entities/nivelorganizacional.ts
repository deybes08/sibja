import { Entidad } from './entidad';

export class NivelOrganizacional {
    idnivelorganizacional: number;
    nivel:                 number;
    descripcion:           string;
    fecha_inicio:          Date;
    fecha_fin:             Date;
    estado:                number;
    estado_registro:       boolean;
    usuario_creacion:      string;
    fecha_creacion:        Date;
    host_creacion:         string;    
    entidad:               Entidad;
}