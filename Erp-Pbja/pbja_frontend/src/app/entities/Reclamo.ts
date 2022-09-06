import { EntidadBancaria } from "./entidadBancaria";
import { Persona } from "./persona";
import { PuntoDistribucionSedem } from "./PuntoDistribucionSedem";

export class Reclamo {
    idReclamo: number;
    persona: Persona;
    idUsuario: number;
    motivo: string;
}