package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.AsignacionCentroSalud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IAsignacionCentroSaludDao extends JpaRepository<AsignacionCentroSalud, Long> {

        @Query(value = "select acs.*\n"
                        + "from rrhh.asignacion_centro_salud acs \n"
                        + "join rrhh.documento_asignacion da using(id_documento_asignacion)\n"
                        + "where acs.id_centro_salud = :idCentroSalud and da.idpersona = :idPersona \n"
                        + "and acs.activo and acs.estado_registro and da.activo and da.estado_registro \n"
                        + "limit 1", nativeQuery = true)
        AsignacionCentroSalud findAsignacionCentroSalud(Long idPersona, Long idCentroSalud);

        @Query(value = "select acs.*\n"
                        + "from rrhh.asignacion_centro_salud acs \n"
                        + "join rrhh.documento_asignacion da using(id_documento_asignacion)\n"
                        + "where acs.id_centro_salud = :idCentroSalud \n"
                        + "and acs.activo and acs.estado_registro and da.activo and da.estado_registro \n"
                        + "limit 1", nativeQuery = true)
        AsignacionCentroSalud findAsignacionIdCentroSalud(Long idCentroSalud);

        @Query(value = "select acs.*\n"
                        + "from rrhh.asignacion_centro_salud acs \n"
                        + "join rrhh.documento_asignacion da using(id_documento_asignacion)\n"
                        + "where acs.id_centro_salud = :idCentroSalud \n"
                        + "and acs.estado_registro and da.estado_registro \n"
                        + "limit 1", nativeQuery = true)
        AsignacionCentroSalud findAsignacionIdCentroSaludValidacion(Long idCentroSalud);
}
