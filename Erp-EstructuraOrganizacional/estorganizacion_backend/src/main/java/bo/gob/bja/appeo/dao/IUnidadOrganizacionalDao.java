package bo.gob.bja.appeo.dao;

import bo.gob.bja.appeo.entities.UnidadOrganizacional;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IUnidadOrganizacionalDao extends JpaRepository<UnidadOrganizacional, Long> {

        List<UnidadOrganizacional> findByEstadoRegistro(Boolean estadoRegistro);

        @Query(value = "select uo.* \n"
                        + "from estructura_organizacional.unidad_organizacional uo \n"
                        + "where uo.estado_registro  is true \n"
                        + "and uo.idda = :idda", nativeQuery = true)
        List<UnidadOrganizacional> findByDirecccionAdministrativa(Long idda);

        @Query(value = "select * from estructura_organizacional.unidad_organizacional uo \n"
                        + "where uo.estado_registro  is true \n"
                        + "and uo.idda = ?1 \n"
                        + "and (replace(upper(uo.descripcion),' ','') like concat('%',replace(replace(upper(?2),' ',''), '*', '%'), '%')\n"
                        + "or replace(upper(uo.sigla),' ','') like concat('%', replace(replace(upper(?2),' ',''),'*', '%'), '%')\n"
                        + "or cast (uo.fecha_inicio as varchar)like concat('%',replace(replace(?2,' ',''), '*', '%'), '%') \n"
                        + "or cast(uo.fecha_fin as varchar) like concat('%',replace(replace(?2,'', ''), '*', '%'), '%') )   \n"
                        + "group by uo.iduo order by (uo.descripcion)", countQuery = "select count(*) from estructura_organizacional.unidad_organizacional uo \n"
                                        + "where uo.estado_registro  is true \n"
                                        + "and uo.idda = ?1 \n"
                                        + "and (replace(uo.descripcion,' ','') like concat('%',replace(replace(upper(?2),' ',''), '*', '%'), '%')\n"
                                        + "or cast (uo.fecha_inicio as varchar)like concat('%',replace(replace(?2,' ',''), '*', '%'), '%') \n"
                                        + "or cast(uo.fecha_fin as varchar) like concat('%',replace(replace(?2,'', ''), '*', '%'), '%') )   \n"
                                        + "group by uo.iduo order by (uo.descripcion)", nativeQuery = true)
        Page<UnidadOrganizacional> findUnidadOrganizacional(Long idda, String descripcion, Pageable pageable);

        @Query(value = "select uo.* \n"
                        + "from estructura_organizacional.unidad_organizacional uo \n"
                        + "where uo.estado_registro  is true \n"
                        + "and uo.id_infraestructura = :id", nativeQuery = true)
        List<UnidadOrganizacional> findByIdInfraestructura(Long id);

        @Query(value = "select uo.*\n"
                        + "from estructura_organizacional.unidad_organizacional uo \n"
                        + "join rrhh.infraestructura i on i.id_infraestructura = uo.id_infraestructura \n"
                        + "where uo.idda =1 \n"
                        + "and i.id_departamento in (\n"
                        + "	select d.id_departamento \n"
                        + "	from seguridad.usuariodepartamento ud join nucleo.departamento d using(id_departamento)\n"
                        + "	join seguridad.usuario u on ud.idusuario = u.idusuario \n"
                        + "	where u.usuario = :usuario \n"
                        + ")\n"
                        + "order by uo.descripcion;", nativeQuery = true)
        List<UnidadOrganizacional> infraestructuraPorUsuario(String usuario);

        @Query(value = "select uo.*\n"
                        + "from estructura_organizacional.unidad_organizacional uo \n"
                        + "join rrhh.infraestructura i on i.id_infraestructura = uo.id_infraestructura \n"
                        + "where \n"
                        + " i.id_departamento in (\n"
                        + "	select d.id_departamento \n"
                        + "	from seguridad.usuariodepartamento ud join nucleo.departamento d using(id_departamento)\n"
                        + "	join seguridad.usuario u on ud.idusuario = u.idusuario \n"
                        + "	where u.usuario = :usuario \n"
                        + ")\n"
                        + "order by uo.descripcion;", nativeQuery = true)
        List<UnidadOrganizacional> infraestructuraPorUsuarioCompleto(String usuario);

        @Query(value = "select \n"
                        + "    uo.* \n"
                        + "from \n"
                        + "    estructura_organizacional.unidad_organizacional uo \n"
                        + "where \n"
                        + "    uo.id_infraestructura = :idInfraestructura \n"
                        + "limit 1 ", nativeQuery = true)
        UnidadOrganizacional findByInfraestructura(Long idInfraestructura);

        @Query(value = "select \n"
                        + "	uo.* \n"
                        + "from \n"
                        + "	rrhh.asignacion_municipio am \n"
                        + "inner join nucleo.municipio m on \n"
                        + "	m.id_municipio = am.id_municipio \n"
                        + "inner join nucleo.provincia p on \n"
                        + "	p.id_provincia = m.id_provincia \n"
                        + "inner join nucleo.departamento d on \n"
                        + "	d.id_departamento = p.id_departamento \n"
                        + "inner join rrhh.infraestructura i on \n"
                        + "	i.id_departamento = d.id_departamento \n"
                        + "inner join estructura_organizacional.unidad_organizacional uo on \n"
                        + "	uo.id_infraestructura = i.id_infraestructura \n"
                        + "where \n"
                        + "	am.id_memorandum = :idMemorandum \n"
                        + "	and \n"
                        + "	uo.id_infraestructura <> 1 \n"
                        + "limit 1", nativeQuery = true)
        UnidadOrganizacional unidadOrganizacionalByMemorandum(Long idMemorandum);
}
