package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.AsignacionCentroSalud;

public interface IAsignacionCentroSaludService {

    public AsignacionCentroSalud findById(Long id);

    public AsignacionCentroSalud findAsignacionCentroSalud(Long idPersona, Long idCentroSalud);
    
    public AsignacionCentroSalud findAsignacionIdCentroSalud( Long idCentroSalud);    
    
    public AsignacionCentroSalud findAsignacionIdCentroSaludValidacion( Long idCentroSalud);    
}
