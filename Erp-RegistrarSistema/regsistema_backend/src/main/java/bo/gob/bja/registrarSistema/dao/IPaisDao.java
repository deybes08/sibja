package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.registrarSistema.entities.Pais;

public interface IPaisDao extends JpaRepository<Pais, Long>{
    
    @Query(value = "select * \n"
    + "from nucleo.pais \n"
    + "where descripcion_pais like concat('%', :descripcion, '%') \n"
    + "order by descripcion_pais",
    countQuery =  "select count(*) \n"
    + "from nucleo.pais \n"
    + "where descripcion_pais like concat('%', :descripcion, '%')",nativeQuery = true)
    Page<Pais> findByDescripcion(String descripcion, Pageable pageable);

    List<Pais> findByEstadoTrue();
}
