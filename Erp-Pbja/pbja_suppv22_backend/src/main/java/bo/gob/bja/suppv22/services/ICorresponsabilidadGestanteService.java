package bo.gob.bja.suppv22.services;

import java.util.List;

import bo.gob.bja.suppv22.entities.CorresponsabilidadGestante;

public interface ICorresponsabilidadGestanteService {
    
    public List<CorresponsabilidadGestante> findAll();

    public CorresponsabilidadGestante findById(Long id);

    public CorresponsabilidadGestante save(CorresponsabilidadGestante corresponsabilidadGestante);

    public void delete(Long id);
}
