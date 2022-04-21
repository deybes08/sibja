package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.TipoPaquete;

public interface ITipoPaqueteService {
    
    public List<TipoPaquete> findAll();

    public TipoPaquete findById(Long id);

    public TipoPaquete save(TipoPaquete tipoPaquete);

    public void delete(Long id);
}
