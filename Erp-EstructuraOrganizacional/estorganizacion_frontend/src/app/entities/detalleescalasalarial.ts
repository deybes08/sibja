import { Categoria } from "./categoria";
import { EscalaSalarial } from "./escalasalarial";
import { Puesto } from "./puesto";

export class DetalleEscalaSalarial {

    idDetalleEscalaSalarial: number;
    haberBasico: number;
    cantidadItem: number;
    nivelEscalaSalarial: number;
    estado: string;

    escalaSalarial: EscalaSalarial;
    categorias: Categoria;
    puestos: Puesto;
}