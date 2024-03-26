package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.registrarSistema.entities.CentroSalud;
import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface ICentroSaludDao extends JpaRepository<CentroSalud, Long> {

        @Query(value = "select centro_salud.* \n"
                        + "from nucleo.centro_salud \n"
                        + "where nombre_centro_salud like concat('%', replace(?1, '*', '%'), '%') \n"
                        + "and id_municipio = ?2 \n"
                        + "order by codigo desc \n", countQuery = "select count(*) \n"
                                        + "from nucleo.centro_salud \n"
                                        + "where nombre_centro_salud like concat('%', replace(?1, '*', '%'), '%') \n"
                                        + "and id_municipio = ?2", nativeQuery = true)
        Page<CentroSalud> findByDescripcionAndMunicipioOrderByCodigoDesc(String descripcion, Municipio municipio,
                        Pageable pageable);

        @Query(value = "select centro_salud.* \n"
                        + "from nucleo.asignacion_redsalud_centrosalud inner join nucleo.red_salud on asignacion_redsalud_centrosalud.id_red_salud = red_salud.id_red_salud \n"
                        + "inner join nucleo.centro_salud on asignacion_redsalud_centrosalud.id_centro_salud = centro_salud.id_centro_salud \n"
                        + "where nombre_centro_salud like concat('%', replace(?1, '*', '%'), '%') \n"
                        + "and red_salud.id_red_salud = ?2 and asignacion_redsalud_centrosalud.estado = true", countQuery = "select count(*) \n"
                                        + "from nucleo.asignacion_redsalud_centrosalud inner join nucleo.red_salud on asignacion_redsalud_centrosalud.id_red_salud = red_salud.id_red_salud \n"
                                        + "inner join nucleo.centro_salud on asignacion_redsalud_centrosalud.id_centro_salud = centro_salud.id_centro_salud \n"
                                        + "where nombre_centro_salud like concat('%', replace(?1, '*', '%'), '%') \n"
                                        + "and red_salud.id_red_salud = ?2 and asignacion_redsalud_centrosalud.estado = true", nativeQuery = true)
        Page<CentroSalud> findByDescripcionAndRedSaludAsignados(String descripcion, RedSalud redSalud,
                        Pageable pageable);

        @Query(value = "select centro_salud.* \n"
                        + "from nucleo.centro_salud \n"
                        + "where estado = true \n"
                        + "and not exists (select * \n"
                        + "                from nucleo.asignacion_redsalud_centrosalud \n"
                        + "                where estado = true \n"
                        + "                and centro_salud.id_centro_salud = asignacion_redsalud_centrosalud.id_centro_salud \n"
                        + "                and estado = true) \n"
                        + "and id_municipio = ?1", nativeQuery = true)
        List<CentroSalud> findCentroSaludDisponiblesByMunicipio(Municipio municipio);

        @Query(value = "select centro_salud.* \n"
                        + "from nucleo.centro_salud \n"
                        + "inner join nucleo.municipio on municipio.id_municipio = centro_salud.id_municipio \n"
                        + "inner join nucleo.provincia on provincia.id_provincia = municipio.id_provincia \n"
                        + "inner join nucleo.departamento on departamento.id_departamento = provincia.id_departamento \n"
                        + "where not exists (select asignacion_redsalud_centrosalud.* \n"
                        + "                from nucleo.asignacion_redsalud_centrosalud \n"
                        + "                where asignacion_redsalud_centrosalud.id_centro_salud = centro_salud.id_centro_salud) \n"
                        + "and departamento.id_departamento = :idDepartamento", nativeQuery = true)
        List<CentroSalud> findCentroSaludByDepartamento(Long idDepartamento);

        @Query(value = "select cs.* \n"
                        + "from nucleo.centro_salud cs \n"
                        + "where not exists (select cs2.* \n"
                        + "                    from rrhh.asignacion_centro_salud acs \n"
                        + "                    inner join nucleo.centro_salud cs2 on cs2.id_centro_salud = acs.id_centro_salud \n"
                        + "                    inner join rrhh.documento_asignacion da on da.id_documento_asignacion  = acs.id_documento_asignacion \n"
                        + "                    where cs.id_centro_salud = cs2.id_centro_salud and da.activo = true and da.idpersona = :idPersona \n"
                        + "                    and acs.activo = true) \n"
                        + "and cs.id_municipio = :idMunicipio and cs.estado = true", nativeQuery = true)
        List<CentroSalud> findCentroSaludByMunicipioAndAsignacionMedico(Long idMunicipio, Long idPersona);

        @Query(value = "select cs.*\n"
                        + "from nucleo.centro_salud cs\n"
                        + "join rrhh.asignacion_centro_salud acs using(id_centro_salud)\n"
                        + "join rrhh.documento_asignacion da using(id_documento_asignacion)\n"
                        + "where cs.estado and cs.estado_registro \n"
                        + "and acs.estado_registro and da.estado_registro and da.activo  \n"
                        + "and da.idpersona = :idPersona and acs.activo = true", nativeQuery = true)
        List<CentroSalud> centrosAsignadosMedico(Long idPersona);

        @Query(value = "select cs.*\n"
                        + "from rrhh.documento_asignacion da \n"
                        + "inner join rrhh.asignacion_centro_salud acs on acs.id_documento_asignacion = da.id_documento_asignacion \n"
                        + "inner join nucleo.centro_salud cs on cs.id_centro_salud = acs.id_centro_salud \n"
                        + "where da.idpersona = :idPersona and acs.activo = true", nativeQuery = true)
        List<CentroSalud> findtodosCentrosSaludAsignadosMedico(Long idPersona);

        @Query(value = "select \n"
                        + "	cs.* \n"
                        + "from \n"
                        + "	rrhh.documento_asignacion da \n"
                        + "inner join rrhh.asignacion_centro_salud acs on \n"
                        + "	acs.id_documento_asignacion = da.id_documento_asignacion \n"
                        + "inner join nucleo.centro_salud cs on \n"
                        + "	cs.id_centro_salud = acs.id_centro_salud \n"
                        + "where \n"
                        + "	da.idpersona = :idPersona \n"
                        + "	and acs.activo = true \n"
                        + "	and cs.id_municipio = :idMunicipio", nativeQuery = true)
        List<CentroSalud> findAllCentrosSaludAsignadosMedicoMunicipio(Long idMunicipio, Long idPersona);
        
        @Query(value = "select centro_salud.*\n"
        		+ "from nucleo.centro_salud \n"
        		+ "inner join nucleo.municipio on municipio.id_municipio = centro_salud.id_municipio \n"
        		+ "inner join nucleo.provincia on provincia.id_provincia = municipio.id_provincia \n"
        		+ "inner join nucleo.departamento on departamento.id_departamento = provincia.id_departamento \n"
        		+ "where exists (select asignacion_redsalud_centrosalud.* \n"
        		+ "                from nucleo.asignacion_redsalud_centrosalud \n"
        		+ "                where asignacion_redsalud_centrosalud.id_centro_salud = centro_salud.id_centro_salud) \n"
        		+ "and departamento.id_departamento = :idDepartment ", nativeQuery = true)
        List<CentroSalud> findAllHealthCenterAssignedDepartment(Long idDepartment);
        
        @Query(value = "select cs.*\n" +
            "from nucleo.centro_salud cs \n" +
            "join nucleo.municipio m on cs.id_municipio = m.id_municipio \n" +
            "join nucleo.provincia p on p.id_provincia = m.id_provincia \n" +
            "join nucleo.departamento d on d.id_departamento = p.id_departamento \n" +
            "where cs.nombre_centro_salud ilike '%'|| :descripcion ||'%'\n" +
            "order by cs.nombre_centro_salud \n" +
            "limit 10;", nativeQuery = true)
        List<CentroSalud> searchByDescripcion(String descripcion);
        
        @Query(value = "select cs.*\n" +
            "from nucleo.centro_salud cs \n" +           
            "where cs.id_centro_salud=:id\n" +
            "order by cs.nombre_centro_salud \n" +
            "limit 10;", nativeQuery = true)
        List<CentroSalud> findByIdList(Long id);
        
        @Query(value = "select cs.*\n"
        		+ "from nucleo.centro_salud cs\n"
        		+ "inner join nucleo.asignacion_redsalud_centrosalud acs on acs.id_centro_salud = cs.id_centro_salud\n"
        		+ "inner join nucleo.red_salud rs on rs.id_red_salud = acs.id_red_salud \n"
        		+ "where acs.estado and cs.estado and rs.estado \n"
        		+ "and rs.id_red_salud  = :idRedSalud", nativeQuery = true)
        List<CentroSalud> findAllHealthCenterAssignedRedHealth(Long idRedSalud);
        
        @Query(value = "select cs.*\n"
        		+ "from nucleo.centro_salud cs\n"
        		+ "inner join nucleo.asignacion_redsalud_centrosalud acs on acs.id_centro_salud = cs.id_centro_salud\n"
        		+ "inner join nucleo.red_salud rs on rs.id_red_salud = acs.id_red_salud \n"
        		+ "where rs.codigo in (:codeHealthNetwork) and acs.estado and cs.estado and rs.estado\n"
        		+ "group by cs.id_centro_salud \n"
        		+ "order by cs.id_centro_salud asc", nativeQuery = true)
        List<CentroSalud> findAllHealthCenterAssignedByCodeHealthNetwork(List<String> codeHealthNetwork);
        
        
}
