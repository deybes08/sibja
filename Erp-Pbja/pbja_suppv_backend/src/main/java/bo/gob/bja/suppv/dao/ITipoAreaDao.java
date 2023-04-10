package bo.gob.bja.suppv.dao;

<<<<<<< HEAD
import bo.gob.bja.suppv.entities.TipoArea;
import java.util.List;
=======

import java.util.List;

>>>>>>> ernesto
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

<<<<<<< HEAD
=======
import bo.gob.bja.suppv.entities.TipoArea;

>>>>>>> ernesto
public interface ITipoAreaDao extends JpaRepository<TipoArea, Long> {

    @Query(value = "SELECT * FROM rrhh.parametricas inner join nucleo_bono.tipo_area \n"
            + "on parametricas.id_parametrica = tipo_area.id_parametrica \n"
            + "WHERE descripcion like concat('%', :descripcion, '%') \n"
            + "ORDER BY parametricas.id_parametrica", countQuery = "SELECT count(*) FROM rrhh.parametricas inner join nucleo_bono.tipo_area \n"
                    + "on parametricas.id_parametrica = tipo_area.id_parametrica \n"
                    + "WHERE descripcion like concat('%', :descripcion, '%')", nativeQuery = true)
    Page<TipoArea> findTipoAreaByDescripcion(String descripcion, Pageable pageable);

    List<TipoArea> findByEstadoTrue();
}
