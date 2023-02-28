package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Memorandum;

import java.util.List;

public interface IMemorandumDao extends JpaRepository<Memorandum, Long> {

        @Query(value = "select memorandum.*, 0 as clazz_ \n"
                        + "from rrhh.memorandum join rrhh.condicion_laboral using(id_condicion_laboral) \n"
                        + "join rrhh.file_personal using(id_file_personal) \n"
                        + "join rrhh.tipo_memorandum using(id_tipo_memorandum) \n"
                        + "where memorandum.nro_memorandum ilike concat('%', replace(:nroMemorandum, '*', '%'), '%') \n"
                        + "and id_tipo_memorandum=:idTipoMemorandum and id_file_personal=:idFilePersonal", countQuery = "select count(memorandum.*) \n"
                                        + "from rrhh.memorandum join rrhh.condicion_laboral using(id_condicion_laboral) \n"
                                        + "join rrhh.file_personal using(id_file_personal) \n"
                                        + "join rrhh.tipo_memorandum using(id_tipo_memorandum) \n"
                                        + "where memorandum.nro_memorandum ilike concat('%', replace(:nroMemorandum, '*', '%'), '%') \n"
                                        + "and id_tipo_memorandum=:idTipoMemorandum and id_file_personal=:idFilePersonal", nativeQuery = true)
        Page<Memorandum> findByTipoMemorandumAndFilePersonal(Long idTipoMemorandum, Long idFilePersonal,
                        String nroMemorandum, Pageable pageable);

        @Query(value = "select m.*, 0 as clazz_\n" +
                        "from rrhh.memorandum m\n" +
                        "inner join rrhh.tipo_memorandum tm on tm.id_tipo_memorandum = m.id_tipo_memorandum\n" +
                        "inner join rrhh.condicion_laboral cl on cl.id_condicion_laboral = m.id_condicion_laboral\n" +
                        "inner join rrhh.file_personal fp on fp.id_file_personal = cl.id_file_personal\n" +
                        "where fp.id_file_personal = :idFilePersonal and cl.estado and m.nombre_archivo is not null", nativeQuery = true)
        List<Memorandum> listarMemorandumsByIdFilePersonal(Long idFilePersonal);

        @Query(value = "select m.*, 0 as clazz_\n" +
                        "from rrhh.memorandum m\n" +
                        "inner join rrhh.tipo_memorandum tm on tm.id_tipo_memorandum = m.id_tipo_memorandum\n" +
                        "inner join rrhh.condicion_laboral cl on cl.id_condicion_laboral = m.id_condicion_laboral\n" +
                        "inner join rrhh.file_personal fp on fp.id_file_personal = cl.id_file_personal\n" +
                        "where fp.id_file_personal = :idFilePersonal and cl.estado", nativeQuery = true)
        List<Memorandum> getAllMemorandumsByIdFilePersonal(Long idFilePersonal);

        @Query(value = "select memorandum.*, 0 as clazz_ \n"
                        + "from rrhh.memorandum join rrhh.condicion_laboral using(id_condicion_laboral) \n"
                        + "join rrhh.file_personal using(id_file_personal) \n"
                        + "join rrhh.tipo_memorandum using(id_tipo_memorandum) \n"
                        + "where memorandum.nro_memorandum ilike concat('%', replace(:nroMemorandum, '*', '%'), '%') \n"
                        + "and id_file_personal=:idFilePersonal \n"
                        + "and memorandum.id_memorandum not in (select memorandum_designacion.id_memorandum from rrhh.memorandum_designacion where memorandum_designacion.id_memorandum = memorandum.id_memorandum) \n"
                        + "order by memorandum.id_memorandum desc", countQuery = "select count(memorandum.*) \n"
                                        + "from rrhh.memorandum join rrhh.condicion_laboral using(id_condicion_laboral) \n"
                                        + "join rrhh.file_personal using(id_file_personal) \n"
                                        + "join rrhh.tipo_memorandum using(id_tipo_memorandum) \n"
                                        + "where memorandum.nro_memorandum ilike concat('%', replace(:nroMemorandum, '*', '%'), '%') \n"
                                        + "and id_file_personal=:idFilePersonal \n"
                                        + "and memorandum.id_memorandum not in (select memorandum_designacion.id_memorandum from rrhh.memorandum_designacion where memorandum_designacion.id_memorandum = memorandum.id_memorandum)", nativeQuery = true)
        Page<Memorandum> findByMemorandumsByFilePersonal(Long idFilePersonal, String nroMemorandum, Pageable pageable);

        Memorandum findByMemorandumActivoTrueAndEmpleadoIdpersona(Long IdPersona);

        @Query(value = "select m.*, 0 as clazz_ \n"
                        + "from \n"
                        + "rrhh.memorandum m \n"
                        + "inner join rrhh.tipo_memorandum tm \n"
                        + "on \n"
                        + "tm.id_tipo_memorandum = m.id_tipo_memorandum \n"
                        + "where \n"
                        + "m.memorandum_activo = true \n"
                        + "and tm.estado = true \n"
                        + "and tm.grupo_asignacion = true \n"
                        + "and m.idpersona  = :idPersona", nativeQuery = true)
        Memorandum findMemorandumGrupoActivo(Long idPersona);

        @Query(value = "select m.*, 0 as clazz_ \n"
                        + "from \n"
                        + "	rrhh.memorandum m \n"
                        + "inner join rrhh.tipo_memorandum tm \n"
                        + "	on \n"
                        + "	m.id_tipo_memorandum = tm.id_tipo_memorandum \n"
                        + "where \n"
                        + "	tm.grupo_asignacion \n"
                        + "	and \n"
                        + "	tm.ver_fecha_fin = false \n"
                        + "	and \n"
                        + "	m.memorandum_activo = false \n"
                        + "	and \n"
                        + "	m.idpersona  = :idPersona \n"
                        + "order by m.id_memorandum desc \n"
                        + "limit 1;", nativeQuery = true)
        Memorandum findUltimoMemorandum(Long idPersona);
}
