package bo.gob.bja.rrhhbackend.dao;

import bo.gob.bja.rrhhbackend.entities.PermisoHora;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IPermisoHoraDao extends JpaRepository<PermisoHora, Long> {
    
    @Query(value = "select * from rrhh.permiso_hora where id_justificacion = ?1 ", nativeQuery = true)
    List<PermisoHora> findByIdJustificacion(Long id);
}
