package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.AsignacionTitularSuppv;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IAsignacionTitularSuppvDao extends JpaRepository<AsignacionTitularSuppv, Long> {

    @Query(value = "select ats.*\n"
            + "from subsidio.asignacion_titular_suppv ats join subsidio.subsidio s using(id_subsidio)\n"
            + "where id_subsidio = :id and ats.estado_registro and s.estado_registro", nativeQuery = true)
    AsignacionTitularSuppv findAsignacionTitularSuppvByIdSubsidio(Long id);

    @Query(value = "select * from subsidio.asignacion_titular_suppv ats \n"
            + "where estado_registro = false and id_subsidio = :id "
            + "group by ats.id_asignacion_titular_suppv, ats.id_subsidio, ats.id_titular, ats.estado_registro ", nativeQuery = true)
    List<AsignacionTitularSuppv> listarAnterioresTitulares(Long id);
}
