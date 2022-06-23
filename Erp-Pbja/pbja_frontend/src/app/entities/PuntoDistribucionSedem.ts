import { Localidad } from "./Localidad";
import { Municipio } from "./Municipio";
import { TipoPuntoDistribucion } from "./tipo-punto-distribucion";

export class PuntoDistribucionSedem {
    idPuntoDistribucionSedem: number;
    direccion: string;
    codigo: string;
    nombre: string;
    estado: boolean;
    
    municipio: Municipio;
    tipoPuntoDistribucion: TipoPuntoDistribucion;
}