package bo.gob.bja.suppv.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.PaqueteEntregadoSedem;

public interface IPaqueteEntregadoSedemDao extends JpaRepository<PaqueteEntregadoSedem, Long>{
    
    PaqueteEntregadoSedem findByNroDistribucion(Long idNroDistribucion);
}
