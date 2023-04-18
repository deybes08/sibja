package bo.gob.bja.suppv22.dao;


import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entities.TipoArea;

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
