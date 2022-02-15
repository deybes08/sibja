package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.rrhhbackend.entities.CentroFormacion;

public interface ICentroFormacionDao extends JpaRepository<CentroFormacion, Long>{
    
}
