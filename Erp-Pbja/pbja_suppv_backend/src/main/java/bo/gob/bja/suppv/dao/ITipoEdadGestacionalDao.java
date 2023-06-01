package bo.gob.bja.suppv.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.TipoEdadGestacional;

public interface ITipoEdadGestacionalDao extends JpaRepository<TipoEdadGestacional, Long>{
    
    List<TipoEdadGestacional> findByEstadoRegistroTrue();

    TipoEdadGestacional findByEstado(String estado);
}
