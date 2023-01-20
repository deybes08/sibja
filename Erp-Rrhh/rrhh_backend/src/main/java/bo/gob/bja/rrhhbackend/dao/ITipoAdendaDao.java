package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.TipoAdenda;

public interface ITipoAdendaDao extends JpaRepository<TipoAdenda, Long> {
    
    List<TipoAdenda> findByEstadoTrue();
}
