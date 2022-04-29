package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entitiesSecondary.RedSalud;

public interface IRedSaludService {
    
    public List<RedSalud> listRedSaludByDepartamento(Long IdDepartamento);
}
