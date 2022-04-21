package bo.gob.pbja.subsidio.services;

import java.util.List;

import bo.gob.pbja.subsidio.entities.Causa;

public interface ICausaService {

    public List<Causa> findAll();

    public Causa findById(Long id);

    public Causa save(Causa causa);

    public void delete(Long id);   
}
