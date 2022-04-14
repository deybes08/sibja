package bo.gob.pbja.subsidio.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.pbja.subsidio.entities.TipoPaquete;

public interface ITipoPaqueteDao extends JpaRepository<TipoPaquete, Long> {
    
}
