package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.TipoSancion;

public interface ITipoSancionDao extends JpaRepository<TipoSancion, Long> {
    
}
