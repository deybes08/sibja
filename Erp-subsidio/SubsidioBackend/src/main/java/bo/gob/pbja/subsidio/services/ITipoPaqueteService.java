package bo.gob.pbja.subsidio.services;

import java.util.List;

import bo.gob.pbja.subsidio.entities.TipoPaquete;

public interface ITipoPaqueteService {
    
    public List<TipoPaquete> findAll();

    public TipoPaquete findById(Long id);

    public TipoPaquete save(TipoPaquete tipoPaquete);

    public void delete(Long id);
}
