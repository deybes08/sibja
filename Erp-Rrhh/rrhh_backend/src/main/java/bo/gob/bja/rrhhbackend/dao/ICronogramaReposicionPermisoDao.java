package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.entities.CronogramaReposicionPermiso;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ICronogramaReposicionPermisoDao extends JpaRepository<CronogramaReposicionPermiso, Long> {

    @Query(value = "select * from rrhh.cronograma_reposicion_permiso where id_justificacion = ?1 ", nativeQuery = true)
    List<CronogramaReposicionPermiso> findByIdJustificacion(Long id);
}
