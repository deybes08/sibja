package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.ControlSubsidio;

public interface IControlSubsidioService {

    public ControlSubsidio findById(Long id);

    public ControlSubsidio save(ControlSubsidio controlSubsidio);

}
