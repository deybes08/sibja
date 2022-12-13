package bo.gob.bja.pbjaGerencial.services;

import java.util.List;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.RedSalud;

public interface IRedSaludService {
    
    public List<RedSalud> listRedSaludByDepartamento(String codigoDepartamento);
}
