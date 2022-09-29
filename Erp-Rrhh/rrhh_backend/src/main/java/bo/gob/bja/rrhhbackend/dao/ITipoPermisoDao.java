package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.entities.TipoPermiso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ITipoPermisoDao extends JpaRepository<TipoPermiso, Long> {

    @Query(value = "select lp.*, tp.tipo_permiso from rrhh.limite_permitido lp\n" +
            "inner join rrhh.tipo_permiso tp on lp.id_limite_permitido = tp.id_limite_permitido\n" +
            "where upper(tp.tipo_permiso || lp.descripcion) like upper('%' || replace(trim(:valor), ' ', '%') || '%') and lp.estado = true", nativeQuery = true)
    Page<TipoPermiso> findByTipoPermisoAndDescripcion(String valor, Pageable pageable);

}
