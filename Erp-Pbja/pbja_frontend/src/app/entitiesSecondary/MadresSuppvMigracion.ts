export class MadresSuppvMigracion {

    id: number;
    idMadre: number;
    idMadreSuppv: number;
    
    permitido: string;
    causa: string;
    nroEmbarazo: number;
    fum: Date;
    aro: boolean;
    tipoPaquete: string;
    nroPaquete: number;    
    nroFormulario: string; 
    fechaControlMedico: Date;
    fechaVigencia: Date;
    idCorresponsabilidadMadre: number;
    fup: Date;
    tallaCm: number;
    embarazo: string;

    codigoEstablecimiento: string = '';    
    documentoIdentidadMedico: string = '';
}