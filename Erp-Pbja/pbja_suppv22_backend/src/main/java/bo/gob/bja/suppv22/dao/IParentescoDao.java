package bo.gob.bja.suppv22.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entities.Parentesco;

public interface IParentescoDao extends JpaRepository<Parentesco, Long> {
    
    @Query(value = "SELECT parentesco.*, 0 as clazz_ \n" 
    + "FROM nucleo_bono.parentesco \n" 
    + "WHERE descripcion_parentesco like '%' || replace(?1, '*', '%') || '%' \n" 
    + "group by id_parentesco \n" 
    + "order by (descripcion_parentesco)",
    countQuery = "SELECT count(*) \n" 
    + "FROM nucleo_bono.parentesco \n" 
    + "WHERE descripcion_parentesco like concat('%', replace(?1, '*', '%'), '%') \n" 
    + "group by id_parentesco \n" 
    + "order by (descripcion_parentesco)",nativeQuery = true)
    Page<Parentesco> findParentescos(String descripcion,Pageable pageable); 
}
