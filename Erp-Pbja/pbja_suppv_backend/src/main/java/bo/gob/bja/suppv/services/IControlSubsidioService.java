package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.ControlSubsidio;
import bo.gob.bja.suppv.entities.Subsidio;

public interface IControlSubsidioService {

    public List<ControlSubsidio> findAll();

    public ControlSubsidio findById(Long id);

    public ControlSubsidio save(ControlSubsidio controlSubsidio);

    public void delete(Long id);
    
    public List<Subsidio> findBySubsidio(Subsidio subsidio);
}
