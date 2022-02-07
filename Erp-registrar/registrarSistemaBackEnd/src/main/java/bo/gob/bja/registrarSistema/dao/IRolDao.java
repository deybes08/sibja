package bo.gob.presidencia.registrarSistema.dao;

import java.util.List;

import bo.gob.presidencia.registrarSistema.entities.Rol;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface IRolDao extends CrudRepository<Rol, Long> {
    
    @Query(value = "SELECT * FROM seguridad.rol WHERE rol like '%' || replace(?1, '*', '%') || '%'", nativeQuery = true)
    List<Rol> findByRol(String rol);
    
///
    @Query(value = "select sr.* \n"
    +"from seguridad.rol as sr \n"
    +"where sr.idsistema =:idsistema and sr.estado = true and sr.idrol \n"
    +"not in (select spr.idrol \n"
    +"from seguridad.permisorol spr join seguridad.rol sro using(idrol) \n"
    +"where sro.idsistema = :idsistema and spr.idpermiso = :idpermiso)", nativeQuery = true)
    List<Rol> rolSinAsignar(Long idpermiso, Long idsistema);

    @Query(value = "select sr.* \n"
    +"from seguridad.permisorol spr join seguridad.rol sr using(idrol) \n"
    +"where sr.idsistema = :idsistema and spr.idpermiso = :idpermiso and sr.estado = true", nativeQuery = true)
    List<Rol> rolAsignados(Long idpermiso, Long idsistema);
    
    @Query(value= " select distinct r.*\n" +
    "	from seguridad.usuario u \n" +
    "	inner join seguridad.usuariopermiso u2  on u2.idusuario = u.idusuario \n" +
    "	inner join seguridad.permisorol p2  on p2.idpermiso =u2.idpermiso \n" +
    "	inner join seguridad.permiso p  on p.idpermiso = p2.idpermiso \n" +
    "	inner join seguridad.rol r on p2.idrol =r.idrol \n" +
    "	inner join seguridad.rolsubmenu r2 on r2.idrol =p2.idrol \n" +
    "	inner join seguridad.submenu s on s.idsubmenu = r2.idsubmenu \n" +
    "	inner join seguridad.menu m on m.idmenu = s.idmenu \n" +
    "	inner join seguridad.sistema s2 on s2.idsistema = m.idsistema \n" +
    "	where u.idusuario =:idusuario and s2.sigla =:sigla\n" +
    "	    and m.estado = true and s.estado =true and r.estado = true" , nativeQuery=true)
    List<Rol> rolPorUsuarioYsistema(Long idusuario,String sigla);
}