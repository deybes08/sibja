package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.CorresponsabilidadGestante;

public interface ICorresponsabilidadGestanteService {
    
    public List<CorresponsabilidadGestante> findAll();

    public CorresponsabilidadGestante findById(Long id);

    public CorresponsabilidadGestante save(CorresponsabilidadGestante corresponsabilidadGestante);

    public void delete(Long id);
}
