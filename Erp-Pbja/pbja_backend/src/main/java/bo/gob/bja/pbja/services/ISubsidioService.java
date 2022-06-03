package bo.gob.bja.pbja.services;

import java.util.List;


import bo.gob.bja.pbja.entities.Subsidio;
import bo.gob.bja.pbja.entities.CorresponsabilidadMadre;

public interface ISubsidioService {

    public List<Subsidio> findAll();

    public Subsidio findById(Long id);

    public Subsidio save(Subsidio subsidio);

    public void delete(Long id);
    
    public List<CorresponsabilidadMadre> findByCorresponsabilidadMadre(CorresponsabilidadMadre CorresponsabilidadMadre);
}
