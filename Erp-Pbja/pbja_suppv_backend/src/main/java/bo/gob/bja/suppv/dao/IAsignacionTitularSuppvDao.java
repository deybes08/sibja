package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.AsignacionTitularSuppv;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IAsignacionTitularSuppvDao extends JpaRepository<AsignacionTitularSuppv, Long> {

    @Query(value = "select ats.*\n"
            + "from subsidio.asignacion_titular_suppv ats join subsidio.subsidio s using(id_subsidio)\n"
            + "where id_subsidio = :id and ats.estado", nativeQuery = true)
    AsignacionTitularSuppv findAsignacionTitularSuppvByIdSubsidio(Long id);
}
