package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Memorandum;

public interface IMemorandumDao extends JpaRepository<Memorandum, Long> {

    @Query(value = "select memorandum.*, 0 as clazz_ \n"
    + "from rrhh.memorandum join rrhh.condicion_laboral using(id_condicion_laboral) \n"
    + "join rrhh.file_personal using(id_file_personal) \n"
    + "join rrhh.tipo_memorandum using(id_tipo_memorandum) \n" 
    + "where memorandum.nro_memorandum ilike concat('%', replace(:nroMemorandum, '*', '%'), '%') \n"
    + "and id_tipo_memorandum=:idTipoMemorandum and id_file_personal=:idFilePersonal",
    countQuery =  "select count(memorandum.*) \n"
    + "from rrhh.memorandum join rrhh.condicion_laboral using(id_condicion_laboral) \n"
    + "join rrhh.file_personal using(id_file_personal) \n"
    + "join rrhh.tipo_memorandum using(id_tipo_memorandum) \n" 
    + "where memorandum.nro_memorandum ilike concat('%', replace(:nroMemorandum, '*', '%'), '%') \n"
    + "and id_tipo_memorandum=:idTipoMemorandum and id_file_personal=:idFilePersonal",
    nativeQuery = true)
    Page<Memorandum> findByTipoMemorandumAndFilePersonal(Long idTipoMemorandum, Long idFilePersonal, String nroMemorandum, Pageable pageable);
}
