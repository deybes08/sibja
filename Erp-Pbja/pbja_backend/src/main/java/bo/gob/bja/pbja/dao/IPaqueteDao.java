package bo.gob.bja.pbja.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbja.entities.Paquete;

public interface IPaqueteDao extends JpaRepository<Paquete, Long>{
    
    @Query(value = "SELECT paquete.*, 0 as clazz_ \n" 
    + "FROM subsidio.paquete \n" 
    + "WHERE descripcion_paquete like '%' || replace(?1, '*', '%') || '%' \n" 
    + "and estado = true \n"
    + "group by id_paquete \n" 
    + "order by (descripcion_paquete)",
    countQuery = "SELECT count(*) \n" 
    + "FROM subsidio.paquete \n" 
    + "WHERE descripcion_paquete like concat('%', replace(?1, '*', '%'), '%') \n" 
    + "and estado = true \n"
    + "group by id_paquete \n" 
    + "order by (descripcion_paquete)",nativeQuery = true)
    Page<Paquete> findPaquetes(String descripcion,Pageable pageable); 
}
