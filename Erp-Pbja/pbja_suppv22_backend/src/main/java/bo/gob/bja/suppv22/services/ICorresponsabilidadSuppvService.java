package bo.gob.bja.suppv22.services;

import java.util.List;

import bo.gob.bja.suppv22.entitiesSecondary.CorresponsabilidadSuppv;

public interface ICorresponsabilidadSuppvService {
    
    public List<CorresponsabilidadSuppv> buscaGestanteSuppvCorresponsabilidad(Long idGestante);
}
