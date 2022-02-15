package bo.gob.bja.registrarSistema.services;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface IRedSaludService {
    
    public List<RedSalud> findAll();

    public RedSalud findById(Long id);

    public RedSalud save(RedSalud redSalud);

    public void delete(Long id);
}
