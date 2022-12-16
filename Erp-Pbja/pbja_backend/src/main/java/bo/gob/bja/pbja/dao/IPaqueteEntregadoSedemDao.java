package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.PaqueteEntregadoSedem;

public interface IPaqueteEntregadoSedemDao extends JpaRepository<PaqueteEntregadoSedem, Long>{
    
    PaqueteEntregadoSedem findByNroDistribucion(Long idNroDistribucion);
}
