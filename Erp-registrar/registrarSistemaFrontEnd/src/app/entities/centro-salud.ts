import { Municipio } from "./municipio";
import { RedSalud } from "./red-salud";

export class CentroSalud {

    idCentroSalud: number;
    nombreCentroSalud: string;
    codigo: string;
    telefono: string;
    direccion: string;
    estado: boolean;

    redSalud: RedSalud;
    municipio: Municipio;
}