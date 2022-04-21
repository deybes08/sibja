package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.Producto;

public interface IProductoService {
    
    public List<Producto> findAll();

    public Producto findById(Long id);

    public Producto save(Producto producto);

    public void delete(Long id);
}
