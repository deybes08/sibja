package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.AsignacionCentroSalud;
import bo.gob.bja.rrhhbackend.entities.CentroSalud;

public interface IAsignacionCentroSaludDao extends JpaRepository<AsignacionCentroSalud, Long> {

    @Query(value = "select acs.* \n"
            + "from rrhh.asignacion_centro_salud acs \n"
            + "inner join rrhh.documento_asignacion da on da.id_documento_asignacion = acs.id_documento_asignacion \n"
            + "inner join nucleo.centro_salud cs on cs.id_centro_salud = acs.id_centro_salud \n"
            + "where acs.estado_registro=true and acs.id_documento_asignacion = :idDocumentoAsignacion", nativeQuery = true)
    List<AsignacionCentroSalud> findCentroSaludAsignados(Long idDocumentoAsignacion);

    @Query(value = "select acs.* \n"
            + "from rrhh.documento_asignacion da \n"
            + "inner join rrhh.asignacion_centro_salud acs on acs.id_documento_asignacion = da.id_documento_asignacion \n"
            + "inner join nucleo.centro_salud cs on cs.id_centro_salud = acs.id_centro_salud \n"
            + "where da.idpersona = :idPersona and acs.activo = true", nativeQuery = true)
    List<AsignacionCentroSalud> findCentrosSaludAsignadosMedico(Long idPersona);

    @Query(value = "update rrhh.asignacion_centro_salud acs set activo = false\n"
            + "from nucleo.centro_salud cs, rrhh.documento_asignacion da\n"
            + "where id_municipio = :idMunicipio and da.idpersona = :idPersona\n"
            + "and cs.id_centro_salud = acs.id_centro_salud \n"
            + "and da.id_documento_asignacion = acs.id_documento_asignacion returning acs.*  ", nativeQuery = true)
    List<AsignacionCentroSalud> bajaCentrosDeSaludPorIdMunicipio(Long idMunicipio, Long idPersona);

    @Query(value = "select acs.* from rrhh.asignacion_centro_salud acs inner join nucleo.centro_salud cs \n"
            + "on acs.id_centro_salud = cs.id_centro_salud inner join rrhh.documento_asignacion da \n"
            + "on acs.id_documento_asignacion = da.id_documento_asignacion inner join nucleo.persona p \n"
            + "on da.idpersona = p.idpersona \n"
            + "where p.nro_documento = :documentoMedico and cs.codigo = :codigoEstablecimiento"
            , nativeQuery = true)
    List<AsignacionCentroSalud> findMedicoCentrosSalud(String documentoMedico, String codigoEstablecimiento);
    
    @Query(value = "select cs.*\n"
    		+ "from rrhh.documento_asignacion da \n"
    		+ "inner join rrhh.asignacion_centro_salud acs on acs.id_documento_asignacion = da.id_documento_asignacion \n"
    		+ "inner join nucleo.centro_salud cs on cs.id_centro_salud = acs.id_centro_salud \n"
            + "where da.idpersona = :idPersona and acs.activo = true", nativeQuery = true)
    List<CentroSalud> findtodosCentrosSaludAsignadosMedico(Long idPersona);
}
