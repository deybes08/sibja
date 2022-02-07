package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.TipoInfraccion;

public interface ITipoInfraccionDao extends JpaRepository<TipoInfraccion, Long> {
    
}
