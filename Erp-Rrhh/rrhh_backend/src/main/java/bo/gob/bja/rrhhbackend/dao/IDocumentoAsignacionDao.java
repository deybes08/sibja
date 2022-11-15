package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.DocumentoAsignacion;
import bo.gob.bja.rrhhbackend.entities.Medico;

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
}
