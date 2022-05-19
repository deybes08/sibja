package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.Paquete;

public interface IPaqueteDao extends JpaRepository<Paquete, Long>{
    
}
