package bo.gob.bja.suppv.dao;

import bo.gob.bja.suppv.entities.Ampliacion;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IAmpliacionDao extends JpaRepository<Ampliacion, Long> {

    @Query(
            value = "select * from subsidio.ampliaciones "
            + "where id_paquete_habilitado = :id and estado_registro "
            + "order by id_ampliacion desc",
            nativeQuery = true)
    List<Ampliacion> findByIdPaquete(Long id);
}
