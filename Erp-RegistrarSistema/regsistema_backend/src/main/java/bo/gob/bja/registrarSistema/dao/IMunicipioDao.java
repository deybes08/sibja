package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.registrarSistema.entities.Municipio;
import bo.gob.bja.registrarSistema.entities.Provincia;

public interface IMunicipioDao extends JpaRepository<Municipio, Long> {

        @Query(value = "select * \n"
                        + "from nucleo.municipio \n"
                        + "where id_provincia = ?2 and descripcion like concat('%' , replace(?1, '*', '%'), '%') \n"
                        + "order by municipio.codigo", countQuery = "select count(*) \n"
                                        + "from nucleo.municipio \n"
                                        + "where id_provincia = ?2 and descripcion like concat('%' , replace(?1, '*', '%'), '%')", nativeQuery = true)
        Page<Municipio> findByDescripcionAndProvinciaOrderByDescripcionDesc(String descripcion, Provincia provincia,
                        Pageable pageable);

        List<Municipio> findByProvinciaAndEstadoTrue(Provincia provincia);

        @Query(value = "select m.id_municipio, m.codigo,   m.descripcion || ' (' || p.descripcion || ')'  as descripcion ,  m.estado, m.idprovincia, m.id_provincia \n"
                        + "from nucleo.municipio m join nucleo.provincia p on m.id_provincia =p.id_provincia \n"
                        + "where not exists (select municipio.id_municipio \n"
                        + "					from nucleo.municipio \n"
                        + "					inner join rrhh.asignacion_municipio am \n"
                        + "					on municipio.id_municipio = am.id_municipio \n"
                        + "					inner join rrhh.memorandum_designacion md \n"
                        + "					on md.id_memorandum = am.id_memorandum \n"
                        + "					where am.id_memorandum = :idMemorandum \n"
                        + "					and m.id_municipio = municipio.id_municipio)\n"
                        + "and m.estado = true and p.id_departamento = :idDepartamento \n"
                        + "order by m.descripcion", nativeQuery = true)
        List<Municipio> findMunicipiosLibrePorMemorandumAndProvincia(Long idMemorandum, Long idDepartamento);

        @Query(value = "select m.* \n"
                        + "from rrhh.asignacion_municipio am \n"
                        + "inner join rrhh.memorandum_designacion md on md.id_memorandum = am.id_memorandum \n"
                        + "inner join rrhh.memorandum me on me.id_memorandum = md.id_memorandum \n"
                        + "inner join nucleo.municipio m on m.id_municipio = am.id_municipio \n"
                        + "where am.activo = true and me.memorandum_activo and me.idpersona = :idPersona", nativeQuery = true)
        List<Municipio> findMunicipiosAsignadosAllMedico(Long idPersona);

        @Query(value = "select * \n"
                        + "from nucleo.municipio m \n"
                        + "where not exists (select * \n"
                        + "                                from nucleo.asignacion_redsalud_municipio arm \n"
                        + "                                where arm.id_municipio = m.id_municipio \n"
                        + "                                and arm.id_red_salud = :idRedSalud) \n"
                        + "and m.id_provincia = :idProvincia and m.estado = true", nativeQuery = true)
        List<Municipio> findMunicipiosLibresByRedSaludAndProvincia(Long idProvincia, Long idRedSalud);

        Municipio findByCodigoAndEstadoTrue(String codigoMunicipio);

        @Query(value = "select m.id_municipio, m.codigo, \n"
                        + "concat(m.descripcion, ' (', p.descripcion ,')') as descripcion, m.estado, m.id_provincia \n"
                        + "from nucleo.provincia p \n"
                        + "inner join nucleo.municipio m on p.id_provincia = m.id_provincia \n"
                        + "where not exists (select * \n"
                        + "                  from estructura_organizacional.item_municipio im \n"
                        + "                  where im.estado = true and im.idorganigramadetalle = :idOrganigramaDetalle \n"
                        + "                  and im.id_municipio = m.id_municipio) \n"
                        + "and id_departamento = :idDepartamento", nativeQuery = true)
        List<Municipio> findMunicipiosSinAsignar(Long idDepartamento, Long idOrganigramaDetalle);

        @Query(value = "select * \n"
                        + "from nucleo.municipio m join nucleo.provincia p on m.id_provincia = p.id_provincia  \n"
                        + "where p.id_departamento  = :idDepartamento  and m.estado = true and p.estado = true ", nativeQuery = true)
        List<Municipio> findMunicipiosPorDepartamento(Long idDepartamento);

        @Query(value = "select \n"
                        + "    m.* \n"
                        + "from \n"
                        + "    nucleo.municipio m \n"
                        + "inner join nucleo.provincia p on \n"
                        + "    p.id_provincia = m.id_provincia \n"
                        + "inner join nucleo.departamento d on \n"
                        + "    d.id_departamento = p.id_departamento \n"
                        + "where d.id_departamento = :idDepartamento", nativeQuery = true)
        List<Municipio> findMunicipiosByDepartamento(Long idDepartamento);

        @Query(value = "select \n"
                        + "	m.id_municipio, \n"
                        + "	m.codigo, \n"
                        + "	concat(m.descripcion,' (',p.descripcion ,') - (', d.descripcion,')') as descripcion, \n"
                        + "	m.estado, \n"
                        + "	m.id_provincia \n"
                        + "from \n"
                        + "	nucleo.provincia p \n"
                        + "inner join nucleo.municipio m on \n"
                        + "	p.id_provincia = m.id_provincia \n"
                        + "inner join nucleo.departamento d on \n"
                        + "	d.id_departamento = p.id_departamento \n"
                        + "where \n"
                        + "	m.estado \n"
                        + "	and p.estado", nativeQuery = true)
        List<Municipio> findAllMunicipiosActivos();
        
        @Query(value = "select m.* \n"
                + "from nucleo.municipio m \n"
                + "inner join nucleo.provincia p on p.id_provincia = m.id_provincia \n"
                + "inner join nucleo.departamento d on d.id_departamento = p.id_departamento \n"
                + "where d.codigo in (:codeDepartment) and m.estado and p.estado and d.estado  \n"
                + "order by m.id_municipio asc", nativeQuery = true)
        List<Municipio> findAllMunicipalityAssignedByCodeDepartamento(List<String> codeDepartment);
}
