package bo.gob.bja.correspondencia.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.correspondencia.entities.Carpeta;

public interface ICarpetaDao extends JpaRepository<Carpeta, Long>{
    
}
