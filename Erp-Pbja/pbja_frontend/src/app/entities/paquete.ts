import { ConvenioSedem } from "./convenioSedem";
import { TipoPaquete } from "./tipoPaquete";

export class Paquete {
  idPaquete:          number;
  descripcionPaquete: string;
  estado:             boolean;
  tipoPaquete:        TipoPaquete;
  convenioSedem:      ConvenioSedem;
}
