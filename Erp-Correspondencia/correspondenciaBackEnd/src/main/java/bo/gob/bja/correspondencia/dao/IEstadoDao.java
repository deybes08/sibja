package bo.gob.bja.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.correspondencia.entities.Estado;

public interface IEstadoDao extends JpaRepository<Estado, Long>{
    
}
