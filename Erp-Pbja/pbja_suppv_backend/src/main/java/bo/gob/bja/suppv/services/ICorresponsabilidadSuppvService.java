package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entitiesSecondary.CorresponsabilidadSuppv;

public interface ICorresponsabilidadSuppvService {
    
    public List<CorresponsabilidadSuppv> buscaGestanteSuppvCorresponsabilidad(Long idGestante);
}
