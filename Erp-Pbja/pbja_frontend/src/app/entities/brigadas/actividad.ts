import { Municipio } from "../municipio";

export class Actividad {
    idActividad: number;
    mes: string;
    gestion:number;
    tipo: string;
    municipio:Municipio;
    lugar: string;
    desde:string;
    hasta: string;
    observacion:string;
    estadoActividad: string;
  }
  