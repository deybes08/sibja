import { Municipio } from './municipio';


export class CentroSalud {

    idCentroSalud: number;
    nombreCentroSalud: string;
    codigo: string;
    telefono: string;
    direccion: string;
    estado: boolean;
    ambito: string;
    tipo: string;
    institucion: string;
    subsector: string;
    nivel: string;

    municipio: Municipio;
}