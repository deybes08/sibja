package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.Requisito;

public interface IRequisitoDao extends JpaRepository<Requisito, Long> {
    
    List<Requisito> findByEstadoTrue();
}
