package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Infraestructura;

public interface IInfraestructuraDao extends JpaRepository<Infraestructura, Long> {
    
    List<Infraestructura> findByEstadoTrue();
}
