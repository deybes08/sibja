package bo.gob.bja.suppv22.services;

import java.util.List;

import bo.gob.bja.suppv22.entities.Subsidio;

public interface ISubsidioService {

    public List<Subsidio> findAll();

    public Subsidio findById(Long id);

    public Subsidio save(Subsidio subsidio);

    public void delete(Long id);
}
