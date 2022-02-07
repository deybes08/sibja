package bo.gob.presidencia.appeo.services;

import bo.gob.presidencia.appeo.entities.Cargos;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ICargosService {
    
    public List<Cargos> findByAll();
    
    public Cargos findById(Long id);
    
    public Cargos save(Cargos cargos);
    
    public List<Cargos> findByEstadoRegistro();
    
    public Page<Cargos> findCargos(String descripcion, Pageable pageable);
       
}