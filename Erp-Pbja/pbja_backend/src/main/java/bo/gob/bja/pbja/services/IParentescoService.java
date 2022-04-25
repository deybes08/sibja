package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.Parentesco;

public interface IParentescoService {
 
    public List<Parentesco> findAll();

    public Parentesco findById(Long id);

    public Parentesco save(Parentesco parentesco);

    public void delete(Long id);
}
