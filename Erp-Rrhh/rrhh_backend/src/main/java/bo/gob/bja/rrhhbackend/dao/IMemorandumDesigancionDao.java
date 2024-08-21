package bo.gob.bja.rrhhbackend.dao;

import java.time.LocalDate;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.MemorandumDesignacion;

public interface IMemorandumDesigancionDao extends JpaRepository<MemorandumDesignacion, Long> {

        @Query(value = "select m.*, md.* \n"
                        + "from rrhh.memorandum_designacion md \n"
                        + "inner join rrhh.memorandum m on md.id_memorandum = m.id_memorandum \n"
                        + "inner join rrhh.tipo_memorandum tm on tm.id_tipo_memorandum = m.id_tipo_memorandum \n"
                        + "inner join rrhh.condicion_laboral cl on cl.id_condicion_laboral = m.id_condicion_laboral \n"
                        + "inner join rrhh.file_personal fp on fp.id_file_personal = cl.id_file_personal \n"
                        + "where upper(m.nro_memorandum) like concat('%', :nroMemorandum, '%') \n"
                        + "and m.id_tipo_memorandum = :idTipoMemorandum and fp.id_file_personal = :idFilePersonal"
                        + " order by m.id_memorandum desc", countQuery = "select count(md.*) \n"
                                        + "from rrhh.memorandum_designacion md \n"
                                        + "inner join rrhh.memorandum m on md.id_memorandum = m.id_memorandum \n"
                                        + "inner join rrhh.tipo_memorandum tm on tm.id_tipo_mem7orandum = m.id_tipo_memorandum \n"
                                        + "inner join rrhh.condicion_laboral cl on cl.id_condicion_laboral = m.id_condicion_laboral \n"
                                        + "inner join rrhh.file_personal fp on fp.id_file_personal = cl.id_file_personal \n"
                                        + "where upper(m.nro_memorandum) like concat('%', :nroMemorandum, '%') \n"
                                        + "and m.id_tipo_memorandum = :idTipoMemorandum and fp.id_file_personal = :idFilePersonal", nativeQuery = true)
        Page<MemorandumDesignacion> findByTipoMemorandumDesignacionAndFilePersonal(Long idTipoMemorandum,
                        Long idFilePersonal,
                        String nroMemorandum, Pageable pageable);

        MemorandumDesignacion findByEmpleadoIdpersonaAndMemorandumActivoTrue(Long idPersona);

        @Query(value = " select * from rrhh.f_baja_memorandum(:id_file_personal); ", nativeQuery = true)
        List<MemorandumDesignacion> bajaMemorandum(Long id_file_personal);

        @Query(value = "select m.*, md.* \n"
                        + "from rrhh.memorandum_designacion md \n"
                        + "inner join rrhh.memorandum m on md.id_memorandum = m.id_memorandum \n"
                        + "inner join rrhh.tipo_memorandum tm on tm.id_tipo_memorandum = m.id_tipo_memorandum \n"
                        + "inner join rrhh.condicion_laboral cl on cl.id_condicion_laboral = m.id_condicion_laboral \n"
                        + "inner join rrhh.file_personal fp on fp.id_file_personal = cl.id_file_personal \n"
                        + "where upper(m.nro_memorandum) like concat('%', :nroMemorandum, '%') \n"
                        + "and fp.id_file_personal = :idFilePersonal"
                        + " order by m.id_memorandum desc", countQuery = "select count(md.*) \n"
                                        + "from rrhh.memorandum_designacion md \n"
                                        + "inner join rrhh.memorandum m on md.id_memorandum = m.id_memorandum \n"
                                        + "inner join rrhh.tipo_memorandum tm on tm.id_tipo_mem7orandum = m.id_tipo_memorandum \n"
                                        + "inner join rrhh.condicion_laboral cl on cl.id_condicion_laboral = m.id_condicion_laboral \n"
                                        + "inner join rrhh.file_personal fp on fp.id_file_personal = cl.id_file_personal \n"
                                        + "where upper(m.nro_memorandum) like concat('%', :nroMemorandum, '%') \n"
                                        + "and fp.id_file_personal = :idFilePersonal", nativeQuery = true)
        Page<MemorandumDesignacion> findByMemorandumsDesignacionByFilePersonal(Long idFilePersonal,
                        String nroMemorandum,
                        Pageable pageable);

        @Transactional
        @Modifying
        @Query(value = "update \n"
                        + " rrhh.asignacion_municipio \n"
                        + " set \n"
                        + "     activo = false \n"
                        + " where \n"
                        + "     id_memorandum = :IdMemorandum", nativeQuery = true)
        void actulaizarBaja(Long IdMemorandum);

        @Query(value = "select \n"
                        + "	* \n"
                        + "from \n"
                        + "	rrhh.memorandum m \n"
                        + "inner join rrhh.memorandum_designacion md on \n"
                        + "	md.id_memorandum = m.id_memorandum \n"
                        + "where \n"
                        + "	m.id_tipo_memorandum = 7 \n"
                        + "	and m.cerrado \n"
                        + "	and m.memorandum_activo \n"
                        + "	and m.fecha_fin = :fechaFin", nativeQuery = true)
        List<MemorandumDesignacion> memorandumsComision(LocalDate fechaFin);
}
