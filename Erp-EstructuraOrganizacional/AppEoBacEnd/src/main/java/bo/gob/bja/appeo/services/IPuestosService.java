package bo.gob.presidencia.appeo.services;

import bo.gob.presidencia.appeo.entities.Puestos;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface IPuestosService {
    
    public List<Puestos> findByAll();
    
    public Puestos findById(Long id);
    
    public Puestos save(Puestos puestos);
    
    public List<Puestos> findByEstadoRegistro();  
    
    public Page<Puestos> findPuestos(String descripcion, Pageable pageable); 
    
}
