package bo.gob.bja.suppv22.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv22.entities.Producto;

public interface IProductoService {
    
    public List<Producto> findAll();

    public Producto findById(Long id);

    public Producto save(Producto producto);

    public void delete(Long id);

    public Page<Producto> findProductos(String descripcion,Pageable pageable); 
}
