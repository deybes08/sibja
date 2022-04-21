package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.Causa;

public interface ICausaService {

    public List<Causa> findAll();

    public Causa findById(Long id);

    public Causa save(Causa causa);

    public void delete(Long id);   
}
