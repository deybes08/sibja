package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.Subsidio;
import bo.gob.bja.pbja.entities.SuspencionSubsidio;

public interface ISuspencionSubsidioService {

    public List<SuspencionSubsidio> findAll();

    public SuspencionSubsidio findById(Long id);

    public SuspencionSubsidio save(SuspencionSubsidio suspencionSubsidio);

    public void delete(Long id);
    
    public List<SuspencionSubsidio> findBySubsidio(Subsidio subsidio);

    
}
