package bo.gob.presidencia.registrarSistema.dao;

import bo.gob.presidencia.registrarSistema.entities.Permiso;
import java.util.List;
import org.springframework.data.jpa.repository.Query;

import org.springframework.data.repository.CrudRepository;

public interface IPermisoDao extends CrudRepository<Permiso, Long> {
    @Query(value = "select sp.* \n"
    +"from seguridad.permiso as sp  \n"
    +"where sp.idpermiso not in (select sup.idpermiso \n"
    +"from seguridad.usuariopermiso sup where sup.idusuario = :idusuario)", nativeQuery = true)
    List<Permiso> permisoSinAsignar(Long idusuario);

    @Query(value = "select sp.* \n"
    +"from seguridad.usuariopermiso sup join seguridad.permiso sp using(idpermiso)  \n"
    +"where sup.idusuario = :idusuario", nativeQuery = true)
    List<Permiso> permisoAsignados(Long idusuario);
}