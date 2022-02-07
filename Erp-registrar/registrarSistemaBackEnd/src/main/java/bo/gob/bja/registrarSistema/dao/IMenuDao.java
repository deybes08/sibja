package bo.gob.presidencia.registrarSistema.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.presidencia.registrarSistema.entities.Menu;
import bo.gob.presidencia.registrarSistema.entities.Sistema;

public interface IMenuDao extends JpaRepository<Menu, Long>{
    
    @Query(value = "select menu.* \n"
    +"from seguridad.menu join seguridad.submenu using(idmenu) \n"
    +"join seguridad.rolmenu using(idsubmenu) \n"
    +"join seguridad.rol using(idrol) \n"
    +"where idrol=:idrol \n"
    +"group by (idmenu)", nativeQuery = true)
    List<Menu> findMenu(Long idrol);

    @Query(value = "SELECT * FROM seguridad.menu WHERE title like '%' || replace(?1, '*', '%') || '%'", nativeQuery = true)
    List<Menu> findByTitle(String title);

    @Query(value = "select distinct m.* \n" +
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
    "	     and m.estado = true and s.estado =true and r.estado = true ", nativeQuery = true)
    List<Menu> findMenuUsuario(Long idusuario,String sigla ); 

    List<Menu> findBySistema(Sistema sistema);

    List<Menu> findBySistemaAndEstadoTrue(Sistema sistema);
    
    /*@Query(name="listaSubmenu")
    List<Menu> findMenuUsuario(Long idusuario,String sigla);*/
 
}