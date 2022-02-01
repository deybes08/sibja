package bo.gob.presidencia.appeo.services;

import bo.gob.presidencia.appeo.entities.Entidad;
import java.util.List;


public interface IEntidadService {
    
    public List<Entidad> findByAll();
    
    public Entidad findById(Long id);
    
    public Entidad save(Entidad entidad);
    
    public List<Entidad> findByEstadoRegistro();  
   
}
