package bo.gob.bja.suppv.daoSecondary;

import bo.gob.bja.suppv.entities.AsignacionCentroSalud;
import bo.gob.bja.suppv.entitiesDtos.AsignacionCentroSaludDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IAsignacionCentroSaludDao extends JpaRepository<AsignacionCentroSaludDTO, Long> {

    @Query(value = "select acs.*\n"
            + "from rrhh.asignacion_centro_salud acs \n"
            + "join rrhh.documento_asignacion da using(id_documento_asignacion)\n"
            + "where acs.id_centro_salud = :idCentroSalud and da.idpersona = :idPersona \n"
            + "and acs.activo and acs.estado_registro and da.activo and da.estado_registro \n"
            + "limit 1",
            nativeQuery = true)
    AsignacionCentroSalud findAsignacionCentroSalud(Long idPersona, Long idCentroSalud);
}
