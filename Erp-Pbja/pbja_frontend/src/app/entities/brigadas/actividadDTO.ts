import { Municipio } from "../municipio";

export class ActividadDTO {
    idActividad: number;
    mes: string;
    gestion:number;
    totalBeneficiarios:number;
    tipo: string;
    municipio:Municipio;
    lugar: string;
    desde:string;
    hasta: string;
    observacion:string;
    estadoActividad: string;
  }
  