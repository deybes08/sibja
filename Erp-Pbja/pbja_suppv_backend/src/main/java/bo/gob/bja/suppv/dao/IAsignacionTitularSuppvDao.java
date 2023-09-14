package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.AsignacionTitularSuppv;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IAsignacionTitularSuppvDao extends JpaRepository<AsignacionTitularSuppv, Long> {

        @Query(value = "select \n"
                        + "    ats.* \n"
                        + "from \n"
                        + "    subsidio.asignacion_titular_suppv ats \n"
                        + "join subsidio.subsidio s \n"
                        + "            using(id_subsidio) \n"
                        + "where \n"
                        + "    id_subsidio = :id \n"
                        + "    and ats.estado_registro \n"
                        + "    and s.estado_registro \n"
                        + "    and ats.estado", nativeQuery = true)
        AsignacionTitularSuppv findAsignacionTitularSuppvByIdSubsidio(Long id);

        @Query(value = "select \n"
                        + "	* \n"
                        + "from \n"
                        + "	subsidio.asignacion_titular_suppv ats \n"
                        + "where \n"
                        + "	estado_registro = false \n"
                        + "	and estado \n"
                        + "	and id_subsidio = :id \n"
                        + "group by \n"
                        + "	ats.id_asignacion_titular_suppv, \n"
                        + "	ats.id_subsidio, \n"
                        + "	ats.id_titular, \n"
                        + "	ats.estado_registro", nativeQuery = true)
        List<AsignacionTitularSuppv> listarAnterioresTitulares(Long id);
}
