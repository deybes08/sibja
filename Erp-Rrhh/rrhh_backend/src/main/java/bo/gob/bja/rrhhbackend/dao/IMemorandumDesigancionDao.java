package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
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
            + " order by m.fecha_registro desc",
            countQuery = "select count(md.*) \n"
            + "from rrhh.memorandum_designacion md \n"
            + "inner join rrhh.memorandum m on md.id_memorandum = m.id_memorandum \n"
            + "inner join rrhh.tipo_memorandum tm on tm.id_tipo_memorandum = m.id_tipo_memorandum \n"
            + "inner join rrhh.condicion_laboral cl on cl.id_condicion_laboral = m.id_condicion_laboral \n"
            + "inner join rrhh.file_personal fp on fp.id_file_personal = cl.id_file_personal \n"
            + "where upper(m.nro_memorandum) like concat('%', :nroMemorandum, '%') \n"
            + "and m.id_tipo_memorandum = :idTipoMemorandum and fp.id_file_personal = :idFilePersonal",
             nativeQuery = true)
    Page<MemorandumDesignacion> findByTipoMemorandumDesignacionAndFilePersonal(Long idTipoMemorandum, Long idFilePersonal,
            String nroMemorandum, Pageable pageable);

    MemorandumDesignacion findByEmpleadoIdpersonaAndActivoTrue(Long idPersona);
}
