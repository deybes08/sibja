export class TipoBoleta {

    idTipoBoleta: number;
    descripcion: string;
    dia: boolean;
    goseHaber: boolean;
    estado: boolean;
    reposicion: boolean;

    constructor() {
        this.dia = false;
        this.goseHaber = false;
        this.estado = true;
        this.reposicion = false;
    }
}