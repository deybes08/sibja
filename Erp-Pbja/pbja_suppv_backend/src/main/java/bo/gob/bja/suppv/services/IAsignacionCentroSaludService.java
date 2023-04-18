package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.AsignacionCentroSalud;

public interface IAsignacionCentroSaludService {

    public AsignacionCentroSalud findAsignacionCentroSalud(Long idPersona, Long idCentroSalud);
}
