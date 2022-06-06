package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Requisito;

public interface IRequisitoDao extends JpaRepository<Requisito, Long> {

    List<Requisito> findByEstadoTrue();

    @Query(value = "select * \n"
            + "from rrhh.requisito \n"
            + "inner join rrhh.parametricas on parametricas.id_parametrica = requisito.id_parametrica \n"
            + "where descripcion like concat('%', :descripcion, '%') \n"
            + "order by requisito.id_parametrica desc", countQuery = "select count(*) \n"
                    + "from rrhh.requisito \n"
                    + "inner join rrhh.parametricas on parametricas.id_parametrica = requisito.id_parametrica \n"
                    + "where descripcion like concat('%', :descripcion, '%')", nativeQuery = true)
    Page<Requisito> findByDescripcion(String descripcion, Pageable pageable);
}
