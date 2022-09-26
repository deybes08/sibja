package bo.gob.bja.pbja.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entities.DetalleAutorizacionTitularSubsidio;

public interface IDetalleAutorizacionTitularSubsidioDao extends JpaRepository<DetalleAutorizacionTitularSubsidio, Long>{
    
    @Query(
    value = "SELECT * \n" 
    + "from subsidio.detalle_autorizacion_titular_subsidio dats inner join subsidio.asignacion_titular_suppv ats \n" 
    + "on dats .id_asignacion_titular_suppv = ats.id_asignacion_titular_suppv \n"
    + "where ats.id_titular = :idtitular and ats.id_subsidio = :idsubsidio", 
    nativeQuery = true)
    DetalleAutorizacionTitularSubsidio findByIdSubsidioAndIdTitular(Long idsubsidio, Long idtitular);
}
