package bo.gob.presidencia.registrarSistema.dao;
import bo.gob.presidencia.registrarSistema.entities.Sistema;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;

//public interface IMenuDao extends JpaRepository<Menu, Long>{
public interface ISistemaDao extends CrudRepository<Sistema, Long> {
    @Query(value ="select distinct s2.*\n" +
    "	from seguridad.usuario u \n" +
    "	inner join seguridad.usuariopermiso u2  on u2.idusuario = u.idusuario \n" +
    "	inner join seguridad.permisorol p2  on p2.idpermiso =u2.idpermiso \n" +
    "	inner join seguridad.permiso p  on p.idpermiso = p2.idpermiso \n" +
    "	inner join seguridad.rol r on p2.idrol =r.idrol \n" +
    "	inner join seguridad.rolsubmenu r2 on r2.idrol =p2.idrol \n" +
    "	inner join seguridad.submenu s on s.idsubmenu = r2.idsubmenu \n" +
    "	inner join seguridad.menu m on m.idmenu = s.idmenu \n" +
    "	inner join seguridad.sistema s2 on s2.idsistema = m.idsistema \n" +
    "	where u.idusuario =:idusuario\n" +
    "	   and m.estado = true and s.estado =true and r.estado = true" ,nativeQuery = true)        
    List<Sistema> findByUsuario(Long idusuario);

    List<Sistema> findByActivoTrue();
}