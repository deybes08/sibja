package bo.gob.bja.pbja.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.DetalleCausa;
import bo.gob.bja.pbja.entities.Causa;

public interface IDetalleCausaDao extends JpaRepository<DetalleCausa, Long>{
    
    List<DetalleCausa> findByCausa(Causa causa); 
}
