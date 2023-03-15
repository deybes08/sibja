import { DireccionAdministrativa } from './direccionadministrativa';
import { Infraestructura } from './infraestructura';
import { Municipio } from './Municipio';

export class UnidadOrganizacional {
    iduo:                 number;        
    descripcion:          string;
    funcion:              string;
    fechaInicio:          Date;
    fechaFin:             Date;
    estado:               number;
    estadoRegistro:       boolean;   
    idPadre:              number;
    idda:                 number;
    direccionAdministrativa: DireccionAdministrativa;
    infraestructura: Infraestructura;
    municipio: Municipio;
}