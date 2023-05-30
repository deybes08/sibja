package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entitiesSecondary.CorresponsabilidadesSuppv;

import java.time.LocalDate;
import java.util.List;

public interface ICorresponsabilidadSuppvService {
    
    public List<CorresponsabilidadesSuppv> buscarCorresponsabilidadesMadre(Long id);
    
    public CorresponsabilidadesSuppv buscarCorresponsabilidadMadre(Long id, LocalDate fum, Integer numEmbarzo);
    
}
