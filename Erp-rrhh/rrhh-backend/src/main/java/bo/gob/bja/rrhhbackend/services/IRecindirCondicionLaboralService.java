package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.RecindirCondicionLaboral;

public interface IRecindirCondicionLaboralService {
    
    public RecindirCondicionLaboral findById(Long id);

    public RecindirCondicionLaboral save(RecindirCondicionLaboral recindirCondicionLaboral);
}
