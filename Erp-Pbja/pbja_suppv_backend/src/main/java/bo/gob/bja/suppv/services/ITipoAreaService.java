package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.TipoArea;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ITipoAreaService {
    
    public List<TipoArea> findAll();

    public TipoArea findById(Long id);

    public TipoArea save(TipoArea tipoArea);

    public void delete(Long id);

    public Page<TipoArea> findTipoAreaByDescripcion(String descripcion, Pageable pageable);

    public List<TipoArea> findByEstadoTrue();
    
}
