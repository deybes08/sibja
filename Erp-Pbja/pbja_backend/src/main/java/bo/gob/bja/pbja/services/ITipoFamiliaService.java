package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.TipoFamilia;

public interface ITipoFamiliaService {
    
    public List<TipoFamilia> findAll();

    public TipoFamilia findById(Long id);

    public TipoFamilia save(TipoFamilia tipoFamilia);

    public void delete(Long id);
}
