import { Departamento } from "./departamento";
import { Paquete } from "./paquete";

export class PaqueteDepartamento {
  idPaqueteDepartamento:    number;
  estado:                   boolean;
  departamento:              Departamento;
  paquete:                   Paquete;
}
