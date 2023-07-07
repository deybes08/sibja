package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.TipoEdadGestacional;

public interface ITipoEdadGesetacionalService {
    
    public List<TipoEdadGestacional> findAll();

    public TipoEdadGestacional findById(Long id);

    public TipoEdadGestacional save(TipoEdadGestacional tipoEdadGestacional);

    public void delete(Long id);

    public List<TipoEdadGestacional> findByEstadoRegistroTrue();

    public TipoEdadGestacional findByEstado(String estado);

    public List<TipoEdadGestacional> findTipoEdadGestacionalAsignados(Long idTipoEdadGestacional);
    
    public List<TipoEdadGestacional> findTipoEdadGestacionalInactivos();
}
