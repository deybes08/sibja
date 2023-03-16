package bo.gob.bja.suppv22.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv22.entities.TipoPuntoDistribucion;

public interface ITipoPuntoDistribucionService {
    
    public List<TipoPuntoDistribucion> findAll();

    public TipoPuntoDistribucion findById(Long id);

    public TipoPuntoDistribucion save(TipoPuntoDistribucion TipoPuntoDistribucion);

    public void delete(Long id);

    public Page<TipoPuntoDistribucion> findTipoPuntosDistribucion(String descripcion,Pageable pageable);
}
