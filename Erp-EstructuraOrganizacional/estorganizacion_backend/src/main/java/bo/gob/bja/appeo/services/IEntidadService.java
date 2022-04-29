package bo.gob.bja.appeo.services;

import bo.gob.bja.appeo.entities.Entidad;
import java.util.List;


public interface IEntidadService {
    
    public List<Entidad> findByAll();
    
    public Entidad findById(Long id);
    
    public Entidad save(Entidad entidad);
    
    public List<Entidad> findByEstadoRegistro();  
   
}
