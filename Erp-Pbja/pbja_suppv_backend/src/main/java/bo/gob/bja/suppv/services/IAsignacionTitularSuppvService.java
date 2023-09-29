package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.AsignacionTitularSuppv;
import java.util.List;

public interface IAsignacionTitularSuppvService {

    public AsignacionTitularSuppv save(AsignacionTitularSuppv asignacionTitularSuppv);

    public AsignacionTitularSuppv findAsignacionTitularSuppvByIdSubsidio(Long id);

    public List<AsignacionTitularSuppv> listarAnterioresTitulares(Long id);

}
