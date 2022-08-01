package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entitiesSecondary.CorresponsabilidadSuppv;

public interface ICorresponsabilidadSuppvService {
    
    public List<CorresponsabilidadSuppv> buscaGestanteSuppvCorresponsabilidad(Long idGestante);
}
