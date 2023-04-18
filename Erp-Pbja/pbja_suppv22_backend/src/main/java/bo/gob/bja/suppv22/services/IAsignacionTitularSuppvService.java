package bo.gob.bja.suppv22.services;

import java.util.List;

import bo.gob.bja.suppv22.entities.AsignacionTitularSuppv;

public interface IAsignacionTitularSuppvService {
    
    public List<AsignacionTitularSuppv> findAll();

    public AsignacionTitularSuppv findById(Long id);

    public AsignacionTitularSuppv save(AsignacionTitularSuppv asignacionTitularSuppv);

    public void delete(Long id);

    public List<AsignacionTitularSuppv> devAsignacionTitularSuppvIdsubsidio(Long idsubsidio);

    public List<AsignacionTitularSuppv> devAsignacionTitularSuppvIdBeneficiario(Long idbeneficiario);
}
