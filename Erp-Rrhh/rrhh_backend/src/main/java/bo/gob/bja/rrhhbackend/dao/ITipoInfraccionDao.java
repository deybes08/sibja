package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.TipoInfraccion;

public interface ITipoInfraccionDao extends JpaRepository<TipoInfraccion, Long> {
    
}
