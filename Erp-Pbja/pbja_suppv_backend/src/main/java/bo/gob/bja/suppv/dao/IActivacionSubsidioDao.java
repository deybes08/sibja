package bo.gob.bja.suppv.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.ActivacionSubsidio;

public interface IActivacionSubsidioDao extends JpaRepository<ActivacionSubsidio, Long> {

    @Query(value = "select * \n"
            + "from subsidio.activacion_subsidio as2 \n"
            + "where descripcion_activacion like concat('%', :buscar, '%') \n"
            + "and as2.id_gestion = :idGestion \n"
            + "order by as2.id_activacion_subsidio desc ", countQuery = "select count(*) \n"
                    + "from subsidio.activacion_subsidio as2 \n"
                    + "where descripcion_activacion like concat('%', :buscar, '%') \n"
                    + "and as2.id_gestion = :idGestion", nativeQuery = true)
    Page<ActivacionSubsidio> findByDescripcion(String buscar, Long idGestion, Pageable pageable);

    ActivacionSubsidio findByEstado(String estado);
}
