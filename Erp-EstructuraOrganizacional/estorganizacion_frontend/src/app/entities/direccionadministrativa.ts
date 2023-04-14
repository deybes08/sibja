import { Entidad } from './entidad';
import { UnidadOrganizacional } from './unidadorganizacional';

export class DireccionAdministrativa {
    idda:                 number;
    codigo:               string;
    descripcion:          string;
    sigla:                string;
    fechaInicio:          Date;
    fechaFin:             Date;
    estado:               number;
    estadoRegistro:       boolean;
    usuarioCreacion:      string;
    fechaCreacion:        Date;
    hostCreacion:         string;
    usuarioModificacion:  null;
    fechaModificacion:    null;
    hostModificacion:     null;
    entidad:              Entidad;
    unidadOrganizacional: UnidadOrganizacional[];
}