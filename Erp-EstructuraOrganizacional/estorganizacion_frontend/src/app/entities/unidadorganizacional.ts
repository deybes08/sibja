import { DireccionAdministrativa } from './direccionadministrativa';

export class UnidadOrganizacional {
    iduo:                 number;        
    descripcion:          string;
    sigla:                string;
    funcion:              string;
    fechaInicio:          Date;
    fechaFin:             Date;
    estado:               number;
    estadoRegistro:       boolean;   
    idPadre:              number;
    idda:                 number;
    direccionAdministrativa: DireccionAdministrativa;
}