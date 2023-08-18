package bo.gob.bja.suppv.dao;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.suppv.entities.Producto;

public interface IProductoDao extends JpaRepository<Producto, Long> {
    
    @Query(value = "SELECT producto.*, 0 as clazz_ \n" 
    + "FROM subsidio.producto \n" 
    + "WHERE descripcion_producto like '%' || replace(?1, '*', '%') || '%' \n" 
    + "group by id_producto \n" 
    + "order by (descripcion_producto)",
    countQuery = "SELECT count(*) \n" 
    + "FROM subsidio.producto \n" 
    + "WHERE descripcion_producto like concat('%', replace(?1, '*', '%'), '%') \n" 
    + "group by id_producto \n" 
    + "order by (descripcion_producto)",nativeQuery = true)
    Page<Producto> findProductos(String descripcion,Pageable pageable); 
}
