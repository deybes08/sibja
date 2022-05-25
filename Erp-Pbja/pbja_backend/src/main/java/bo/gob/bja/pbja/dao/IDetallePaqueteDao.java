package bo.gob.bja.pbja.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.DetallePaquete;
import bo.gob.bja.pbja.entities.Paquete;

public interface IDetallePaqueteDao extends JpaRepository<DetallePaquete, Long>{
    
    List<DetallePaquete> findByPaquete(Paquete paquete); 
}
