package bo.gob.bja.servicios.dao;

import bo.gob.bja.servicios.entities.Persona;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IPersonaDao extends JpaRepository<Persona, Long> {

    @Query(value = "select p.idpersona as id_medico, p.nro_documento, p.primer_apellido, p.segundo_apellido, p.tercer_apellido, p.nombres \n"
            + "from \n"
            + "nucleo.persona p \n"
            + "where p.idpersona in (\n"
            + "	select da.idpersona\n"
            + "	from rrhh.asignacion_centro_salud acs \n"
            + "	join rrhh.documento_asignacion da on acs.id_documento_asignacion = da.id_documento_asignacion \n"
            + "	join nucleo.centro_salud cs on cs.id_centro_salud = acs.id_centro_salud \n"
            + "	where acs.estado_registro and da.estado_registro and cs.estado_registro\n"
            + "	and cs.id_municipio = :idMunicipio\n"
            + ")\n"
            + "order by p.primer_apellido, p.segundo_apellido, p.nombres ", nativeQuery = true)
    public List<Object[]> findMedicoByIdMunicipio(Long idMunicipio);

    @Query(value = "select \n"
            + "	p.fecha_nacimiento, \n"
            + "	p.celular, \n"
            + "	p.telefono, \n"
            + "	coalesce(p.direccion, '') as direccion \n"
            + "from nucleo.persona p \n"
            + "where concat(p.nro_documento ,p.complemento) = :numeroDocumento", nativeQuery = true)
    public List<Object[]> findDataBeneficiaria(String numeroDocumento);
}
