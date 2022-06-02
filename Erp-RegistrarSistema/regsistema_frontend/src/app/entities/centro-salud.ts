import { Municipio } from "./municipio";
import { RedSalud } from "./red-salud";

export class CentroSalud {

    idCentroSalud: number;
    nombreCentroSalud: string;
    codigo: string;
    telefono: string;
    direccion: string;
    estado: boolean;
    latitud: string;
    longitud: string;

    redSalud: RedSalud;
    municipio: Municipio;
}