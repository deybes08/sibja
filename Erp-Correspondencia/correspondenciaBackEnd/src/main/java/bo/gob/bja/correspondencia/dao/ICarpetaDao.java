package bo.gob.presidencia.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.presidencia.correspondencia.entities.Carpeta;

public interface ICarpetaDao extends JpaRepository<Carpeta, Long>{
    
}
