package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.TipoContrato;

public interface ITipoContratoService {
    
    public List<TipoContrato> findAll();

    public TipoContrato findById(Long id);

    public TipoContrato save(TipoContrato cargo);

    public void delete(Long id);
}
