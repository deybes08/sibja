package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.TipoAdenda;

public interface ITipoAdendaService {
    
    public List<TipoAdenda> findAll();

    public TipoAdenda findById(Long id);

    public TipoAdenda save(TipoAdenda tipoAdenda);

    public void delete(Long id);

    public List<TipoAdenda> findByEstadoTrue();
}
