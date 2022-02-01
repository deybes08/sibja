package bo.gob.presidencia.correspondencia.services;

import java.util.List;

import bo.gob.presidencia.correspondencia.entities.Estado;

public interface IEstadoService {

    public List<Estado> findAll();

    public Estado findById(Long id);

    public Estado save(Estado estado);

    public void delete(Long id);
}
