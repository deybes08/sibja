package bo.gob.bja.correspondencia.services;

import java.util.List;

import bo.gob.bja.correspondencia.entities.Estado;

public interface IEstadoService {

    public List<Estado> findAll();

    public Estado findById(Long id);

    public Estado save(Estado estado);

    public void delete(Long id);
}
