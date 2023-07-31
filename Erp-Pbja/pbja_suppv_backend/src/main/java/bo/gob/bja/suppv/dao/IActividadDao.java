package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Actividad;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IActividadDao extends JpaRepository<Actividad, Long> {

    @Query(
            value = "SELECT * FROM subsidio.actividad  \n"
            + "WHERE mes like '%' || replace(?1, '*', '%') || '%' \n"
            + "ORDER BY actividad.id_actividad",
            countQuery = "SELECT count(*) FROM subsidio.actividad \n"
            + "WHERE mes like '%' || replace(?1, '*', '%') || '%'",
            nativeQuery = true)
    Page<Actividad> findAllActividadWithPagination(String descripcion, Pageable pageable);
}
