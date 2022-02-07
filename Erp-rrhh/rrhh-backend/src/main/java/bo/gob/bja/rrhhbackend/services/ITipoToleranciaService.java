package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.TipoTolerancia;

public interface ITipoToleranciaService {
    
    public List<TipoTolerancia> findAll();

    public TipoTolerancia findById(Long id);

    public TipoTolerancia save(TipoTolerancia tipoTolerancia);

    public void delete(Long id);
}
