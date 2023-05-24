import { Paquete } from "./paquete";
import { Producto } from "./producto";

export class DetallePaquete {
  idDetallePaquete:   number;
  cantidad:           number;
  estadoRegistro:     boolean;
  paquete:            Paquete;
  producto:           Producto;
}
