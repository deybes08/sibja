import { EntidadBancaria } from "./entidadBancaria";
import { Municipio } from "./Municipio";

export class SucursalEntidadBancaria {
    idSucursal: number;
    direccion: string;
    telefono: string;
    municipio: Municipio;
    entidadbancaria: EntidadBancaria;
}