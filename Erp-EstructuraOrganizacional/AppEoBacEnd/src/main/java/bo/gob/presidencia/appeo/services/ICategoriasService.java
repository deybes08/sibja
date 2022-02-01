package bo.gob.presidencia.appeo.services;

import bo.gob.presidencia.appeo.entities.Categorias;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ICategoriasService {
    
    public List<Categorias> findByAll();
    
    public Categorias findById(Long id);
    
    public Categorias save(Categorias categorias);
    
    public List<Categorias> findByEstadoRegistro();
    
    public Page<Categorias> findCategorias(String descripcion, Pageable pageable);
    
    public List<Categorias> findByEstado(String estado);
}
