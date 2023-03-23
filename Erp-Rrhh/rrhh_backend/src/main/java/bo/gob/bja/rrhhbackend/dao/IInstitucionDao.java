package bo.gob.bja.rrhhbackend.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.rrhhbackend.entities.Institucion;

public interface IInstitucionDao extends JpaRepository<Institucion, Long> {

    @Query(value = "select * \n"
            + "from rrhh.institucion i \n"
            + "where i.institucion like concat('%', :descripcion, '%') \n"
            + "order by i.institucion", countQuery = "select count(*) \n"
                    + "from rrhh.institucion i \n"
                    + "where i.institucion like concat('%', :descripcion, '%')", nativeQuery = true)
    Page<Institucion> findByDescripcion(String descripcion, Pageable pageable);

    List<Institucion> findByCentroFormacionTrue();
}
