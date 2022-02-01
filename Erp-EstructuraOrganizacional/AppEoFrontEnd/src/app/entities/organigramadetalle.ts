import { Cargo } from './cargo';
import { DetalleEscalaSalarial } from './detalleescalasalarial';
import { Organigrama } from './organigrama';
import { Puesto } from './puesto';
import { UnidadOrganizacional } from './unidadorganizacional';

export class OrganigramaDetalle {
    idorganigramadetalle:   number;
    descripcion:            String;
    item:                   String;
    fechaInicio:            Date;
    fechaFin:               Date;
    permitirConsultoria:    Boolean;
    estado:                 String;
    estadoRegistro:         Boolean;
    organigrama:            Organigrama;
    unidadorganizacional:   UnidadOrganizacional;
    cargos:                 Cargo;
    puestos:                Puesto;
    detalleEscalaSalarial:  DetalleEscalaSalarial;
    
}
