package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.EntregaPaquete;

public interface IEntregaPaqueteDao extends JpaRepository<EntregaPaquete, Long>{
    
}
