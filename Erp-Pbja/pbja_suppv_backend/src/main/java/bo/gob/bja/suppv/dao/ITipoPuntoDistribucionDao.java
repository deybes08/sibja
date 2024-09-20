package bo.gob.bja.suppv.dao;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.PuntoDistribucionSedem;
import bo.gob.bja.suppv.entities.TipoPuntoDistribucion;

public interface ITipoPuntoDistribucionDao extends JpaRepository<TipoPuntoDistribucion, Long>{
    
    @Query(value = "SELECT tipo_punto_distribucion.*, 0 as clazz_ \n" 
    + "FROM subsidio.tipo_punto_distribucion \n" 
    + "WHERE descripcion_tipo_punto_distribucion like '%' || replace(?1, '*', '%') || '%' \n" 
    + "group by id_tipo_punto_distribucion \n" 
    + "order by (descripcion_tipo_punto_distribucion)",
    countQuery = "SELECT count(*) \n" 
    + "FROM subsidio.tipo_punto_distribucion \n" 
    + "WHERE descripcion_tipo_punto_distribucion like concat('%', replace(?1, '*', '%'), '%') \n" 
    + "group by id_tipo_punto_distribucion \n" 
    + "order by (descripcion_tipo_punto_distribucion)",nativeQuery = true)
    Page<TipoPuntoDistribucion> findTipoPuntosDistribucion(String descripcion,Pageable pageable); 


   
    
    
}
