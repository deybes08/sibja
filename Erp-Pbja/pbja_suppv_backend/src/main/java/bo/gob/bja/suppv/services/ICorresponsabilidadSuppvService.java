package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entitiesSecondary.CorresponsabilidadesSuppv;
import java.util.List;

public interface ICorresponsabilidadSuppvService {
    
    public List<CorresponsabilidadesSuppv> buscarCorresponsabilidadesMadre(Long id);
    
}
