package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Modalidad;

public interface IModalidadDao extends JpaRepository<Modalidad, Long> {

    @Query(value = "select m.*, p.* \n"
            + "from rrhh.modalidad m \n"
            + "inner join rrhh.parametricas p on p.id_parametrica = m.id_parametrica \n"
            + "where p.descripcion like concat('%', :descripcion, '%') \n"
            + "order by p.descripcion desc", countQuery = "select count(*) \n"
                    + "from rrhh.modalidad m \n"
                    + "inner join rrhh.parametricas p on p.id_parametrica = m.id_parametrica \n"
                    + "where p.descripcion like concat('%', :descripcion, '%')", nativeQuery = true)
    Page<Modalidad> findByDescripcion(String descripcion, Pageable pageable);

    List<Modalidad> findByEstadoTrue();
}
