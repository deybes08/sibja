package bo.gob.bja.suppv22.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv22.entities.TipoFamilia;

public interface ITipoFamiliaService {
    
    public List<TipoFamilia> findAll();

    public TipoFamilia findById(Long id);

    public TipoFamilia save(TipoFamilia tipoFamilia);

    public void delete(Long id);

    public Page<TipoFamilia> findByDescripcion(String descripcionTipoFamilia, Pageable pageable);
}
