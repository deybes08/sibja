import { Municipio } from "./municipio";

export class Localidad {
  idLocalidad: number;
  descripcion: string;
  codigo: string;
  estado: boolean;
  municipio: Municipio;
}
