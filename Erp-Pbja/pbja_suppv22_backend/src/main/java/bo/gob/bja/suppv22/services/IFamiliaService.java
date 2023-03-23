package bo.gob.bja.suppv22.services;

import java.util.List;

import bo.gob.bja.suppv22.entities.Familia;

public interface IFamiliaService {
    
    public List<Familia> findAll();

    public Familia findById(Long id);

    public Familia save(Familia familia);

    public void delete(Long id);
}
