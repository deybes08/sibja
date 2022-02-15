package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.TipoSancion;

public interface ITipoSancionDao extends JpaRepository<TipoSancion, Long> {
    
}
