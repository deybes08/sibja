package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.Embarazo;
import java.util.List;

public interface IEmbarazoService {
    
    public Embarazo findById(Long id);

    public Embarazo save(Embarazo embarazo);

    public List<Embarazo> findEmbarazoByIdPersona(Long idPersona);
    
    public Embarazo findEmbarazoByIdSubsidio(Long id);
    
    public List<Embarazo> verificarNroEmbarazo(Long idPersona, Integer nroEmbarazo);
    
}
