package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.PersonaDTO;

public interface IPersonaDTOService {

    public PersonaDTO getPersona(Long id);
    
    public PersonaDTO getTitularSubsidio(Long id);
}
