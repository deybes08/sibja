package bo.gob.bja.pbja.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entities.AsignacionTitularSuppv;

public interface IAsignacionTitularSuppvDao extends JpaRepository<AsignacionTitularSuppv, Long>{
    
    @Query(value = "select * \n"
    + "from subsidio.asignacion_titular_suppv ats inner join subsidio.subsidio s \n"
    + "on ats.id_subsidio = s.id_subsidio \n"
    + "where s.id_subsidio = :idsubsidio", nativeQuery = true)
    List<AsignacionTitularSuppv> devAsignacionTitularSuppvIdsubsidio(Long idsubsidio);

    @Query(value = "select * \n"
    + "from subsidio.asignacion_titular_suppv ats inner join subsidio.subsidio s \n"
    + "on ats.id_subsidio = s.id_subsidio inner join nucleo_bono.titular t \n"
    + "on ats.id_titular = t.id_titular \n"
    + "where t.idpersona = :idbeneficiario and ats.estado = true", nativeQuery = true)
    List<AsignacionTitularSuppv> devAsignacionTitularSuppvIdBeneficiario(Long idbeneficiario);
}
