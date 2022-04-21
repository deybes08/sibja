package bo.gob.pbja.subsidio.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.pbja.subsidio.entities.Producto;

public interface IProductoDao extends JpaRepository<Producto, Long> {
    
}
