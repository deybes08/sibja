import { Departamento } from "./departamento";

export class Provincia {
    idProvincia: number;
    descripcion: string ;
    estado: boolean;
    codigo: string;

    departamento: Departamento;
}