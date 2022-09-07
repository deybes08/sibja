import {Persona} from './Persona';
import {Pais} from './Pais';

export class Beneficiario extends Persona {
  codigoBeneficiario: string;
  defuncion: boolean;
  tipoMigrado: string;
  idBeneficiarioMigrado: number;
  codigoUnicoMigrado: number;
  pais: Pais;
}
