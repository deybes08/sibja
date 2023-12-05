package bo.gob.bja.suppv.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.Actividad;

public interface IActividadDao extends JpaRepository<Actividad, Long> {

    @Query(value = "select \n"
            + "    a.* \n"
            + "from \n"
            + "subsidio.actividad a \n"
            + "inner join nucleo.municipio m on \n"
            + "  a.id_municipio = m.id_municipio \n"
            + "inner join nucleo.provincia p on \n"
            + "  m.id_provincia = p.id_provincia \n"
            + "inner join nucleo.departamento d on \n"
            + "  p.id_departamento = d.id_departamento \n"
            + "inner join nucleo_bono.tipo_actividad ta on \n"
            + "  a.id_parametrica = ta.id_parametrica \n"
            + "join rrhh.parametricas p1 on \n"
            + "  ta.id_parametrica = p1.id_parametrica \n"
            + "where \n"
            + "  a.mes like concat('%', replace(:mes, '*', '%'), '%') \n"
            + "  and a.id_gestion = :gestion \n"
            + "  and d.descripcion like concat('%', replace(:departamento, '*', '%'), '%') \n"
            + "  and p1.descripcion like concat('%', replace(:tipoActividad, '*', '%'), '%') \n"
            + "  and a.estado_registro = true \n"
            + "order by a.id_actividad desc", countQuery = "select count(*) \n"
                    + "from \n"
                    + "subsidio.actividad a \n"
                    + "inner join nucleo.municipio m on \n"
                    + "a.id_municipio = m.id_municipio \n"
                    + "inner join nucleo.provincia p on \n"
                    + "m.id_provincia = p.id_provincia \n"
                    + "inner join nucleo.departamento d on \n"
                    + "p.id_departamento = d.id_departamento \n"
                    + "inner join nucleo_bono.tipo_actividad ta on \n"
                    + "a.id_parametrica = ta.id_parametrica \n"
                    + "join rrhh.parametricas p1 on \n"
                    + "ta.id_parametrica = p1.id_parametrica \n"
                    + "where \n"
                    + "a.mes like concat('%', replace(:mes, '*', '%'), '%') \n"
                    + "and a.id_gestion = :gestion \n"
                    + "and d.descripcion like concat('%', replace(:departamento, '*', '%'), '%') \n"
                    + "and p1.descripcion like concat('%', replace(:tipoActividad, '*', '%'), '%') \n"
                    + "and a.estado_registro = true", nativeQuery = true)
    Page<Actividad> findAllActividadWithPagination(String mes, String departamento, Pageable pageable, Long gestion,
            String tipoActividad);

}
