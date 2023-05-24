import { ConvenioSedem } from "./convenioSedem";
import { TipoPaquete } from "./tipoPaquete";

export class Paquete {
  idPaquete:          number;
  descripcionPaquete: string;
  estadoRegistro:             boolean;
  estadoPaquete:      string;
  tipoPaquete:        TipoPaquete;
  convenioSedem:      ConvenioSedem;
}
