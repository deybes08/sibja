package bo.gob.bja.suppv.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

import bo.gob.bja.suppv.entities.Causa;

public interface ICausaDao extends JpaRepository<Causa, Long> {

    @Query(
    value = "SELECT * FROM rrhh.parametricas inner join subsidio.causa \n" 
    + "on parametricas.id_parametrica = causa.id_parametrica \n" 
    + "WHERE descripcion like '%' || replace(?1, '*', '%') || '%' \n"
    + "ORDER BY parametricas.id_parametrica", 
    countQuery = "SELECT count(*) FROM rrhh.parametricas inner join subsidio.causa \n" 
    + "on parametricas.id_parametrica = causa.id_parametrica \n" 
    + "WHERE descripcion like '%' || replace(?1, '*', '%') || '%'", 
    nativeQuery = true)
    Page<Causa> findAllCausasWithPagination(String descripcion, Pageable pageable);

    List<Causa> findByEstadoTrueAndTipo(String tipo);
}
