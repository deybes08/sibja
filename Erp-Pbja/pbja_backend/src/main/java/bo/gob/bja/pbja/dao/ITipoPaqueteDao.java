package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.TipoPaquete;

public interface ITipoPaqueteDao extends JpaRepository<TipoPaquete, Long> {
    
}
