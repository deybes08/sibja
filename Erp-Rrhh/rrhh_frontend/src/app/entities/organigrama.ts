import { Entidad } from './entidad';
import { OrganigramaDetalle } from './organigramadetalle';

export class Organigrama {
    idorganigrama:      number;
    version:            String;
    descripcion:        String;
    fechaInicio:        Date;
    fechaFin:           Date;    
    estado:             String;
    estadoRegistro:     boolean;
    entidad:            Entidad;
    organigramaDetalle: OrganigramaDetalle[];    
}

