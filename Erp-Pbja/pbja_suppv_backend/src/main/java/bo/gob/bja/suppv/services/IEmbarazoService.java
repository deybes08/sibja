package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.Embarazo;

public interface IEmbarazoService {
    
    public List<Embarazo> findAll();

    public Embarazo findById(Long id);

    public Embarazo save(Embarazo embarazo);

    public void delete(Long id);
}
