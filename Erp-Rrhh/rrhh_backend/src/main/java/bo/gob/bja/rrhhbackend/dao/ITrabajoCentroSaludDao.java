package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.TrabajoCentroSalud;

public interface ITrabajoCentroSaludDao extends JpaRepository<TrabajoCentroSalud, Long> {

    @Query(value = "select tcs.* \n"
            + "from rrhh.trabajo_centro_salud tcs \n"
            + "inner join rrhh.asignacion_centro_salud acs on acs.id_asignacion_centro_salud = tcs.id_asignacion_centro_salud \n"
            + "inner join nucleo.centro_salud cs on cs.id_centro_salud = tcs.id_centro_salud \n"
            + "where tcs.id_asignacion_centro_salud = :idAsignacionCentroSalud", nativeQuery = true)
    List<TrabajoCentroSalud> findCentroSaludAsignados(Long idAsignacionCentroSalud);
}
