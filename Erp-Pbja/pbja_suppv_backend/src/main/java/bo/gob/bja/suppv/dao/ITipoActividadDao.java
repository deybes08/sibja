package bo.gob.bja.suppv.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.TipoActividad;

public interface ITipoActividadDao extends JpaRepository<TipoActividad, Long>{
    
    List<TipoActividad> findByEstadoTrueAndEstadoRegistroTrue();
}
