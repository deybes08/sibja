package bo.gob.bja.suppv22.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entities.DetalleCausa;
import bo.gob.bja.suppv22.entities.Causa;

public interface IDetalleCausaDao extends JpaRepository<DetalleCausa, Long>{
    
    List<DetalleCausa> findByCausa(Causa causa);

    @Query(value = "select dc.* from subsidio.subsidio s inner join subsidio.suspencion_subsidio ss \n"
            + "on s.id_subsidio = ss.idsubsidio inner join subsidio.detalle_causa dc \n"
            + "on ss.id_suspencion_subsidio = dc.id_suspencion_subsidio \n"
            + "where s.id_subsidio  = :idSubsidio", nativeQuery = true)
    DetalleCausa devDetalleCausaPorSubsidio(Long idSubsidio);
}
