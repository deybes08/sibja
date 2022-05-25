package bo.gob.bja.pbja.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entities.Causa;

public interface ICausaDao extends JpaRepository<Causa, Long> {
    
    @Query(value = "SELECT causa.*, 0 as clazz_ \n" 
    + "FROM subsidio.causa \n" 
    + "WHERE descripcion_causa like '%' || replace(?1, '*', '%') || '%' \n" 
    + "group by id_causa \n" 
    + "order by (descripcion_causa)",
    countQuery = "SELECT count(*) \n" 
    + "FROM subsidio.causa \n" 
    + "WHERE descripcion_causa like concat('%', replace(?1, '*', '%'), '%') \n" 
    + "group by id_causa \n" 
    + "order by (descripcion_causa)",nativeQuery = true)
    Page<Causa> findCausas(String descripcion,Pageable pageable); 

}
