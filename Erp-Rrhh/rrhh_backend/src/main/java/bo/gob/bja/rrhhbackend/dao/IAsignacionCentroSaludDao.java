package bo.gob.bja.rrhhbackend.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.AsignacionCentroSalud;
import bo.gob.bja.rrhhbackend.entities.Medico;

public interface IAsignacionCentroSaludDao extends JpaRepository<AsignacionCentroSalud, Long> {

    @Query(value = "select acs.* \n"
            + "from rrhh.asignacion_centro_salud acs \n"
            + "where upper(acs.nro_documento_asignacion) like concat('%', :nroDocumentoAsignacion, '%') \n"
            + "and acs.idpersona = :idPersona", countQuery = "select count(acs.*) \n"
                    + "from rrhh.asignacion_centro_salud acs \n"
                    + "where upper(acs.nro_documento_asignacion) like concat('%', :nroDocumentoAsignacion, '%') \n"
                    + "and acs.idpersona = :idPersona", nativeQuery = true)
    Page<AsignacionCentroSalud> findAsignacionByMemorandum(Long idPersona,
            String nroDocumentoAsignacion, Pageable pageable);

        AsignacionCentroSalud findByActivoTrueAndMedico(Medico medico);
}
