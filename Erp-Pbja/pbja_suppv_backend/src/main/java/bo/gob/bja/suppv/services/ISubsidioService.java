package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.Subsidio;
import java.util.List;

public interface ISubsidioService {

    public List<Subsidio> verificarSubsidiosActivos(Long idPersona);

    public Subsidio save(Subsidio subsidio);
}
