package bo.gob.bja.pbja.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entities.DetallePaquete;

public interface IDetallePaqueteDao extends JpaRepository<DetallePaquete, Long>{
    
    @Query(value = "SELECT dp.* \n" 
    + "FROM subsidio.detalle_paquete dp \n" 
    + "WHERE dp.idpaquete = :idPaquete ", nativeQuery = true)
    List<DetallePaquete> listaProductoPaquete(String idPaquete); 
}
