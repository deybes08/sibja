package bo.gob.bja.pbjaGerencial.services;

import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Municipio;

public interface IMunicipioService {
    
    public List<Municipio> listMunicipiosByProvincia(Long IdProvincia);
}
