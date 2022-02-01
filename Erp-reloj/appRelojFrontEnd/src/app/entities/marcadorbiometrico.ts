//import { DireccionAdministrativa } from './direccionadministrativa';

import { Piso } from './piso';

export class MarcadorBiometrico {
    idmarcador: number;
    marca: string;
    modelo: string;
    ip: string;
    reconocimientofacial: Boolean;
    reconocimientodactilar: Boolean;
    pin: Boolean;
    nfc: Boolean;
    ubicacion: string;
    puerto: number;
    estadoRegistro: Boolean;
    nombreMarcador: string;
    piso   :        Piso;
}