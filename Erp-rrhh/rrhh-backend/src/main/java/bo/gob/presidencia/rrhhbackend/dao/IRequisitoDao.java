package bo.gob.presidencia.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.rrhhbackend.entities.Requisito;

public interface IRequisitoDao extends JpaRepository<Requisito, Long> {
    
    List<Requisito> findByEstadoTrue();
}
