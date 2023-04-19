package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.AsignacionTitularSuppv;

public interface IAsignacionTitularSuppvService {

    public AsignacionTitularSuppv save(AsignacionTitularSuppv asignacionTitularSuppv);

    public AsignacionTitularSuppv findAsignacionTitularSuppvByIdSubsidio(Long id);
}
