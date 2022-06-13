package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.ControlSubsidio;
import bo.gob.bja.pbja.entities.Subsidio;

public interface IControlSubsidioService {

    public List<ControlSubsidio> findAll();

    public ControlSubsidio findById(Long id);

    public ControlSubsidio save(ControlSubsidio controlSubsidio);

    public void delete(Long id);
    
    public List<Subsidio> findBySubsidio(Subsidio subsidio);
}
