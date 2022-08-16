package bo.gob.bja.pbja.dao;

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
    AsignacionTitularSuppv devAsignacionTitularSuppvIdsubsidio(Long idsubsidio);
}
