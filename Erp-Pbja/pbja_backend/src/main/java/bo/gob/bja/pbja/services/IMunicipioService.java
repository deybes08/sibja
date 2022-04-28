package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entitiesSecondary.Municipio;

public interface IMunicipioService {
    
    public List<Municipio> listMunicipiosByProvincia(Long IdProvincia);
}
