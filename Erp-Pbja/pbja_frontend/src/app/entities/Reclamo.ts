import { EntidadBancaria } from "./entidadBancaria";
import { Persona } from "./persona";
import { PuntoDistribucionSedem } from "./PuntoDistribucionSedem";

export class Reclamo {
    entidadbancaria: EntidadBancaria;
    persona: Persona;
    puntodistribucionsedem: PuntoDistribucionSedem;
    idUsuario: number;
    motivo: string;
    tipo: number;
}