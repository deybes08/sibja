package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Actividad;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IActividadDao extends JpaRepository<Actividad, Long> {

    @Query(value = "select \n"
            + "    a.* \n"
            + "from \n"
            + "subsidio.actividad a \n"
            + "join nucleo.municipio m \n"
            + "  using(id_municipio) \n"
            + "join nucleo.provincia p \n"
            + "  using(id_provincia) \n"
            + "join nucleo.departamento d \n"
            + "  using(id_departamento) \n"
            + "where \n"
            + "  a.mes like concat('%', replace(:mes, '*', '%'), '%') \n"
            + "  and a.id_gestion = :gestion \n"
            + "  and d.descripcion like concat('%', replace(:departamento, '*', '%'), '%') \n"
            + "  and a.tipo like concat('%', replace(:tipo, '*', '%'), '%') \n"
            + "  and a.estado_registro = true \n"
            + "order by a.id_actividad", countQuery = "select \n"
                    + "    a.* \n"
                    + "from \n"
                    + "subsidio.actividad a \n"
                    + "join nucleo.municipio m \n"
                    + "  using(id_municipio) \n"
                    + "join nucleo.provincia p \n"
                    + "  using(id_provincia) \n"
                    + "join nucleo.departamento d \n"
                    + "  using(id_departamento) \n"
                    + "where \n"
                    + "  a.mes like concat('%', replace(:mes, '*', '%'), '%') \n"
                    + "  and a.id_gestion = :gestion \n"
                    + "  and d.descripcion like concat('%', replace(:departamento, '*', '%'), '%') \n"
                    + "  and a.tipo like concat('%', replace(:tipo, '*', '%'), '%') \n"
                    + "  and a.estado_registro = true", nativeQuery = true)
    Page<Actividad> findAllActividadWithPagination(String mes, String departamento, Pageable pageable, Long gestion, String tipo);

}
