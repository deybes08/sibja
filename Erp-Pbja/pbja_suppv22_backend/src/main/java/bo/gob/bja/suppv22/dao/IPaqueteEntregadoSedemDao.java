package bo.gob.bja.suppv22.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv22.entities.PaqueteEntregadoSedem;

public interface IPaqueteEntregadoSedemDao extends JpaRepository<PaqueteEntregadoSedem, Long>{
    
    PaqueteEntregadoSedem findByNroDistribucion(Long idNroDistribucion);
}
