package bo.gob.bja.pbja.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.pbja.entities.Producto;

public interface IProductoDao extends JpaRepository<Producto, Long> {
    
}
