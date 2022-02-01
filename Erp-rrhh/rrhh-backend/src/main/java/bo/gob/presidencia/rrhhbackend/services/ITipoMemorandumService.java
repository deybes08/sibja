package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.TipoMemorandum;

public interface ITipoMemorandumService {
    
    public List<TipoMemorandum> findAll();

    public TipoMemorandum findById(Long id);

    public TipoMemorandum save(TipoMemorandum tipoMemorandum);

    public void delete(Long id);
}
