import { Municipio } from './Municipio';
import { TipoPuntoDistribucion } from './TipoPuntoDistribucion';

export class PuntoDistribucionSedem {
  idPuntoDistribucionSedem: number;
  direccion: string;
  codigo: string;
  nombre: string;
  estado: boolean;

  municipio: Municipio;
  tipoPuntoDistribucion: TipoPuntoDistribucion;
}
