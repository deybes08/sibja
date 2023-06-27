
import { Departamento } from "../departamento";
import { Paquete } from "./paquete";

export class PaqueteDepartamento {
  idPaqueteDepartamento: number;
  estadoRegistro: boolean;
  
  departamento: Departamento;
  paquete: Paquete;
}
