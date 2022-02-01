package bo.gob.presidencia.appeo.services;

import bo.gob.presidencia.appeo.entities.FuenteFinanciamiento;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IFuenteFinanciamientoService {
    
    public List<FuenteFinanciamiento> findAll();

    public FuenteFinanciamiento findById(Long id);

    public FuenteFinanciamiento save(FuenteFinanciamiento fuenteFinanciamiento);
    
    public Page<FuenteFinanciamiento> findFuenteFinanciamiento(String descripcion, Pageable pageable);

    public void delete(Long id);
    
    public List<FuenteFinanciamiento> findByEstadoRegistroTrue();

    public List<FuenteFinanciamiento> findByEstado();
}
