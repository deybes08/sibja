package bo.gob.bja.suppv22.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv22.entities.TipoPaquete;

public interface ITipoPaqueteService {
    
    public List<TipoPaquete> findAll();

    public TipoPaquete findById(Long id);

    public TipoPaquete save(TipoPaquete tipoPaquete);

    public void delete(Long id);

    public Page<TipoPaquete> findTipoPaquetes(String descripcion,Pageable pageable); 
}
