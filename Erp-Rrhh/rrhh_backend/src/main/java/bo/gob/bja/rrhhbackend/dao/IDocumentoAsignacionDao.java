package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.DocumentoAsignacion;
import bo.gob.bja.rrhhbackend.entities.Medico;
import java.util.List;

public interface IDocumentoAsignacionDao extends JpaRepository<DocumentoAsignacion, Long> {

        @Query(value = "select acs.* \n"
                        + "from rrhh.documento_asignacion acs \n"
                        + "where upper(acs.nro_documento_asignacion) like concat('%', :nroDocumentoAsignacion, '%') \n"
                        + "and acs.idpersona = :idPersona order by acs.id_documento_asignacion desc", countQuery = "select count(acs.*) \n"
                                        + "from rrhh.documento_asignacion acs \n"
                                        + "where upper(acs.nro_documento_asignacion) like concat('%', :nroDocumentoAsignacion, '%') \n"
                                        + "and acs.idpersona = :idPersona order by acs.id_documento_asignacion desc", nativeQuery = true)
        Page<DocumentoAsignacion> findAsignacionByMemorandum(Long idPersona,
                        String nroDocumentoAsignacion, Pageable pageable);

        DocumentoAsignacion findByActivoTrueAndMedico(Medico medico);

        @Query(value = " update rrhh.asignacion_centro_salud acs set activo = false\n"
                        + "from   rrhh.documento_asignacion da \n"
                        + "where da.id_documento_asignacion = :idDocumentoAsignacion \n"
                        + "and  da.id_documento_asignacion = acs .id_documento_asignacion\n"
                        + "returning da.*;  ", nativeQuery = true)
        List<DocumentoAsignacion> bajaCentrosSalud(Long idDocumentoAsignacion);

        DocumentoAsignacion findByMemorandumIdMemorandumAndActivoTrue(Long idMemorandum);

        DocumentoAsignacion findByMemorandumIdMemorandum(Long idMemorandum);

        @Query(value = " select \n"
                        + "    da.* \n"
                        + "from \n"
                        + "    rrhh.documento_asignacion da \n"
                        + "where \n"
                        + "    da.activo = false \n"
                        + "    and da.id_memorandum = :idMemorandum \n"
                        + "order by \n"
                        + "    da.id_documento_asignacion desc \n"
                        + "limit 1", nativeQuery = true)
        DocumentoAsignacion findUltimoDocumentoAsignacion(Long idMemorandum);
}
