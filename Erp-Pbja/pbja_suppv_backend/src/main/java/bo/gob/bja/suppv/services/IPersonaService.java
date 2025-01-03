package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.Persona;

public interface IPersonaService {

    public Persona findById(Long id);

    public Persona save(Persona persona);
    
    public Persona getTitularSubsidio(Long id);
    
    public Persona findPersona(Long id);
    
    public List<Persona> findBeneficiarioDisponible(String nroDocumento);
}
