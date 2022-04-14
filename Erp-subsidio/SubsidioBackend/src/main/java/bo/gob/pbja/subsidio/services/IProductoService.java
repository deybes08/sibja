package bo.gob.pbja.subsidio.services;

import java.util.List;

import bo.gob.pbja.subsidio.entities.Producto;

public interface IProductoService {
    
    public List<Producto> findAll();

    public Producto findById(Long id);

    public Producto save(Producto producto);

    public void delete(Long id);
}
