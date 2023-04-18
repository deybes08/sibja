package bo.gob.bja.suppv22.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv22.entities.TipoEmbarazo;

public interface ITipoEmbarazoService {
    
    public List<TipoEmbarazo> findAll();

    public TipoEmbarazo findById(Long id);

    public TipoEmbarazo save(TipoEmbarazo tipoEmbarazo);

    public void delete(Long id);

    public Page<TipoEmbarazo> findTipoEmbarazoByDescripcion(String descripcion,Pageable pageable); 
}
