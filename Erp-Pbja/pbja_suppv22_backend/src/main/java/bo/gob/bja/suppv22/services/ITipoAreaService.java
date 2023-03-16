package bo.gob.bja.suppv22.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv22.entities.TipoArea;

public interface ITipoAreaService {
    
    public List<TipoArea> findAll();

    public TipoArea findById(Long id);

    public TipoArea save(TipoArea tipoArea);

    public void delete(Long id);

    public Page<TipoArea> findTipoAreaByDescripcion(String descripcion, Pageable pageable);

    public List<TipoArea> findByEstadoTrue();
}
