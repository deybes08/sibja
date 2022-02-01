package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.Infraccion;

public interface IInfraccionDao extends JpaRepository<Infraccion, Long> {
    
}
