package bo.gob.presidencia.registrarSistema.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.presidencia.registrarSistema.entities.SubMenu;

public interface ISubMenuDao extends JpaRepository<SubMenu, Long> {

    @Query(value = "select submenu.* \n"
    +"from seguridad.submenu join seguridad.menu using(idmenu) \n"
    +"join seguridad.rolmenu using(idsubmenu) \n"
    +"where rolmenu.idrol = :idrol and submenu.idmenu = :idmenu", nativeQuery = true)
    List<SubMenu> findSubMenuMenu(Long idrol, Long idmenu);
///
    @Query(value = "select sm.* \n"
    +"from seguridad.submenu as sm \n"
    +"where idmenu = :idmenu and sm.estado = true and sm.idsubmenu \n"
    +"not in (select rolsubmenu.idsubmenu \n"
    +"from seguridad.rolsubmenu join seguridad.submenu using(idsubmenu) \n"
    +"where submenu.idmenu = :idmenu and rolsubmenu.idrol = :idrol)", nativeQuery = true)
    List<SubMenu> subMenuSinAsignar(Long idrol, Long idmenu);

    @Query(value = "select sm.* \n"
    +"from seguridad.rolsubmenu srs join seguridad.submenu sm using(idsubmenu) \n"
    +"where sm.idmenu = :idmenu and srs.idrol = :idrol and sm.estado = true", nativeQuery = true)
    List<SubMenu> subMenuAsignados(Long idrol, Long idmenu);
    
    @Query(value = "	select distinct s.*\n" +
    "	from seguridad.usuario u \n" +
    "	inner join seguridad.usuariopermiso u2  on u2.idusuario = u.idusuario \n" +
    "	inner join seguridad.permisorol p2  on p2.idpermiso =u2.idpermiso \n" +
    "	inner join seguridad.permiso p  on p.idpermiso = p2.idpermiso \n" +
    "	inner join seguridad.rol r on p2.idrol =r.idrol \n" +
    "	inner join seguridad.rolsubmenu r2 on r2.idrol =p2.idrol \n" +
    "	inner join seguridad.submenu s on s.idsubmenu = r2.idsubmenu \n" +
    "	inner join seguridad.menu m on m.idmenu = s.idmenu \n" +
    "	inner join seguridad.sistema s2 on s2.idsistema = m.idsistema \n" +
    "	where u.idusuario =:idusuario and s2.sigla =:sigla and  m.idmenu =:idmenu",nativeQuery = true)
    List<SubMenu> subMenuUsuario(Long idusuario,String sigla, Long idmenu);
}