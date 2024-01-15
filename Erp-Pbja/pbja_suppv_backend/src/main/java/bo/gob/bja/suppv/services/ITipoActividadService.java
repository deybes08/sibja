package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.TipoActividad;

public interface ITipoActividadService {
    
    public List<TipoActividad> findAll();

    public TipoActividad findById(Long id);

    public TipoActividad save(TipoActividad tipoActividad);

    public void delete(Long id);

    public List<TipoActividad> findByEstadoTrueAndEstadoRegistroTrue();
}
