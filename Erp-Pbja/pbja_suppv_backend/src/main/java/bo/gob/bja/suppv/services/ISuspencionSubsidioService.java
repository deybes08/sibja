package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.Subsidio;
import bo.gob.bja.suppv.entities.SuspencionSubsidio;

public interface ISuspencionSubsidioService {

    public List<SuspencionSubsidio> findAll();

    public SuspencionSubsidio findById(Long id);

    public SuspencionSubsidio save(SuspencionSubsidio suspencionSubsidio);

    public void delete(Long id);
    
    public SuspencionSubsidio findBySubsidio(Subsidio subsidio);

    
}
