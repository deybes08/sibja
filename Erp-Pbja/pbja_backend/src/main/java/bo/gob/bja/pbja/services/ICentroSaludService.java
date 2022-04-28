package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entitiesSecondary.CentroSalud;

public interface ICentroSaludService {
    
    public List<CentroSalud> listCentroSaludByIdMunicipioAndIdRedSalud(Long IdMunicipio, Long IdRedSalud);
}
