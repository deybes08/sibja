package bo.gob.bja.suppv22.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv22.entities.TipoPaquete;

public interface ITipoPaqueteDao extends JpaRepository<TipoPaquete, Long> {
    
    @Query(value = "SELECT tipo_paquete.*, 0 as clazz_ \n" 
    + "FROM subsidio.tipo_paquete \n" 
    + "WHERE descripcion_tipo_paquete like '%' || replace(?1, '*', '%') || '%' \n" 
    + "group by id_tipo_paquete \n" 
    + "order by (descripcion_tipo_paquete)",
    countQuery = "SELECT count(*) \n" 
    + "FROM subsidio.tipo_paquete \n" 
    + "WHERE descripcion_tipo_paquete like concat('%', replace(?1, '*', '%'), '%') \n" 
    + "group by id_tipo_paquete \n" 
    + "order by (descripcion_tipo_paquete)",nativeQuery = true)
    Page<TipoPaquete> findTipoPaquetes(String descripcion,Pageable pageable); 
}
