import { Municipio } from "../municipio";
import { TipoPuntoDistribucion } from "./tipo-punto-distribucion";

export class PuntoDistribucionSedem {
    idPuntoDistribucionSedem: number;
    direccion: string;
    codigoPuntoDistribucion: string;
    codigo: string;
    nombre: string;
    latitud: string;
    longitud: string;
    estado: boolean;
    
    municipio: Municipio;
    tipoPuntoDistribucion: TipoPuntoDistribucion;
}