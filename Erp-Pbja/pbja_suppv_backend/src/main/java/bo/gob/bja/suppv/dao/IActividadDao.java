package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Actividad;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IActividadDao extends JpaRepository<Actividad, Long> {

    @Query(
            value = "select a.*\n"
            + "from subsidio.actividad a join nucleo.municipio m using(id_municipio)\n"
            + "join nucleo.provincia p using(id_provincia) join nucleo.departamento d using(id_departamento)\n"
            + "where a.mes like '%' || replace(:mes, '*', '%') || '%' and a.gestion = :gestion and d.descripcion like '%' || replace(:departamento, '*', '%') || '%'\n"
            + "and a.estado_registro = true",
            countQuery = "select count(*)\n"
            + "from subsidio.actividad a join nucleo.municipio m using(id_municipio)\n"
            + "join nucleo.provincia p using(id_provincia) join nucleo.departamento d using(id_departamento)\n"
            + "where a.mes like '%' || replace(:mes, '*', '%') || '%' and a.gestion = :gestion and d.descripcion like '%' || replace(:departamento, '*', '%') || '%'\n"
            + "and a.estado_registro = true",
            nativeQuery = true)
    Page<Actividad> findAllActividadWithPagination(String mes, String departamento, Pageable pageable, Integer gestion);

}
