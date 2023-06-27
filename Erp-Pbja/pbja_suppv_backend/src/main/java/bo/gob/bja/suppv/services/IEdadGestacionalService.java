package bo.gob.bja.suppv.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv.entities.EdadGestacional;

public interface IEdadGestacionalService {
    
    public List<EdadGestacional> findAll();

    public EdadGestacional findById(Long id);

    public EdadGestacional save(EdadGestacional edadGestacional);

    public void delete(Long id);

    public Page<EdadGestacional> findByMesGestacion(String mesGestacion, Long idTipoEdadGestacional, Pageable pageable);

    public List<EdadGestacional> findEdadGestacionalMayorCuartoMes();
    
    public List<EdadGestacional> findEdadGestacionalMayorCuartoMesxTipo(String tipo);
}
