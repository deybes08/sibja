package bo.gob.presidencia.appeo.dao;

import bo.gob.presidencia.appeo.entities.Entidad;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;


public interface IEntidadDao extends JpaRepository<Entidad, Long>{
    
    List<Entidad> findByEstadoRegistro(Boolean estadoRegistro);
}