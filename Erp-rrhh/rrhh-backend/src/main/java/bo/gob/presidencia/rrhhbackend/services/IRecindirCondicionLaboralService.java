package bo.gob.presidencia.rrhhbackend.services;

import bo.gob.presidencia.rrhhbackend.entities.RecindirCondicionLaboral;

public interface IRecindirCondicionLaboralService {
    
    public RecindirCondicionLaboral findById(Long id);

    public RecindirCondicionLaboral save(RecindirCondicionLaboral recindirCondicionLaboral);
}
