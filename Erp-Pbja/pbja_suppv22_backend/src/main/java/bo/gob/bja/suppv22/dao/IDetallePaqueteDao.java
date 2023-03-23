package bo.gob.bja.suppv22.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv22.entities.DetallePaquete;
import bo.gob.bja.suppv22.entities.Paquete;

public interface IDetallePaqueteDao extends JpaRepository<DetallePaquete, Long>{
    
    List<DetallePaquete> findByPaquete(Paquete paquete); 
}
