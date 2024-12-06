import { HoraIngreso } from "./HoraIngreso";

export class DetalleHora {

    idDetalleHora: Number;
    tipo: string;
    horaEntrada: Date;
    horaSalida: Date;
    horaInicioEntrada: Date;
    horaFinEntrada: Date;
    horaInicioSalida: Date;
    horaFinSalida: Date;
    tolerancia: number;

    horaIngreso: HoraIngreso;
}