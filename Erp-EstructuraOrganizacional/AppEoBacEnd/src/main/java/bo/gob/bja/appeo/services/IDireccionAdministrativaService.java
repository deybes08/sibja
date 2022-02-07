package bo.gob.presidencia.appeo.services;

import bo.gob.presidencia.appeo.entities.DireccionAdministrativa;
import bo.gob.presidencia.appeo.entities.Entidad;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IDireccionAdministrativaService {
    
    public List<DireccionAdministrativa> findByAll();
    
    public DireccionAdministrativa findById(Long id);
    
    public DireccionAdministrativa save(DireccionAdministrativa da);
    
    public List<DireccionAdministrativa> findByEstadoRegistro();
    
    public List<DireccionAdministrativa> findByEntidad(Entidad entidad);
    
    public Page<DireccionAdministrativa> findDireccionAdministrativa(String descripcion, Long identidad, Pageable pageable); 
}
