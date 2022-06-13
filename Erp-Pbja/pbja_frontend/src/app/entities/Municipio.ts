import { Provincia } from "./Provincia";

export class Municipio {
    idMunicipio: number;
    descripcion: string;
    estado: boolean;
    codigo: string;

    provincia: Provincia;
}