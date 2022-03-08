import { Seguimiento } from "./seguimiento";

export class Beneficiario {

	idbeneficiario: number;
	primerNombre : string;
	segundoNombre : string;
	tercerNombre : string;
	primerApellido : string;
	segundoApellido : string;
	tercerApellido : string;
	nombreCompleto : string;
	documentoIdentidad : string;
	correoElectronico : string;
	fechaNacimiento: Date;
	celular: number;
	cuentaBanco: number;
	extractoBancario : string;
	cartaSolicitud : string;
	cuentaBancoInformatico: number;
	cuentaBancoEstadistico: number;
	verificado: boolean;
	usuarioInformatico : string;
	usuarioEstadistico : string;
	tipoCuenta : string;
	id: number;
	codigoUnico: number;	
	usuarioUpdate: string;
	departamento: string;
	observado: boolean;

	seguimientos: Seguimiento[];
}
