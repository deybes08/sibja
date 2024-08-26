import { Gestion } from "../bja/Gestion";
import { Municipio } from "../municipio";
import { TipoArea } from "../suppv/TipoArea";

export class Actividad {
  idActividad: number;
  nombreBrigada: String;
  mes: string;
  tipo: string;
  municipio:Municipio;
  lugar: string;
  desde:string;
  hasta: string;
  observacion:string;
  estadoActividad: string;
  gestion: Gestion;
  tipoArea: TipoArea;
}
  