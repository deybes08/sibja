package bo.gob.presidencia.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.correspondencia.entities.Estado;

public interface IEstadoDao extends JpaRepository<Estado, Long>{
    
}
