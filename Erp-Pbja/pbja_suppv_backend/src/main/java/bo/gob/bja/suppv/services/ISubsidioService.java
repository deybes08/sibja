package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.Subsidio;

public interface ISubsidioService {

    public List<Subsidio> findAll();

    public Subsidio findById(Long id);

    public Subsidio save(Subsidio subsidio);

    public void delete(Long id);
}
