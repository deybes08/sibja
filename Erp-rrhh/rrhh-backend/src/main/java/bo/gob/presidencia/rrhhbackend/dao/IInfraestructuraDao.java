package bo.gob.presidencia.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.Infraestructura;

public interface IInfraestructuraDao extends JpaRepository<Infraestructura, Long> {
    
}
