package bo.gob.bja.pbjaGerencial.services;

import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.CentroSalud;

public interface ICentroSaludService {
    
    public List<CentroSalud> listCentroSaludByIdMunicipioAndIdRedSalud(Long IdMunicipio, Long IdRedSalud);
    
    public List<CentroSalud> listCentroSaludByIdRedSalud(Long IdRedSalud);
}
