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
    estadoRegistro: boolean;
    
    municipio: Municipio;
    tipoPuntoDistribucion: TipoPuntoDistribucion;
}