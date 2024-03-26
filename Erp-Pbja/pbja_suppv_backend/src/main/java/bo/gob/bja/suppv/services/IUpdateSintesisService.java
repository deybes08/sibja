package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entitiesSecondary.UpdateSintesis;

public interface IUpdateSintesisService {
    
    public List<UpdateSintesis> findAll();

    public UpdateSintesis findById(Long id);

    public UpdateSintesis save(UpdateSintesis updateSintesis);

    public void delete(Long id);

    public void updateGenerate();

    public List<UpdateSintesis> beneficiarioActualizados(Long id);
}
