import { Cargo } from './cargo';
import { Organigrama } from './organigrama';
import { Puesto } from './puesto';
import { UnidadOrganizacional } from './unidadorganizacional';

export class OrganigramaDetalle {
    idorganigramadetalle:   number;
    descripcion:            String;
    fechaInicio:            Date;
    fechaFin:               Date;
    estado:                 String;
    estadoRegistro:         Boolean;
    organigrama:            Organigrama;
    unidadorganizacional:   UnidadOrganizacional;
    cargos:                 Cargo;
    puestos:                Puesto;
    
}
