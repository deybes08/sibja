package bo.gob.bja.suppv.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.suppv.entities.DetallePaquete;
import bo.gob.bja.suppv.entities.Paquete;

public interface IDetallePaqueteDao extends JpaRepository<DetallePaquete, Long>{
    
    List<DetallePaquete> findByPaquete(Paquete paquete); 
}
