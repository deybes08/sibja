package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.AsignacionTitularSuppv;

public interface IAsignacionTitularSuppvService {

    public AsignacionTitularSuppv save(AsignacionTitularSuppv asignacionTitularSuppv);

    public AsignacionTitularSuppv findAsignacionTitularSuppvByIdSubsidio(Long id);

    public List<AsignacionTitularSuppv> listarAnterioresTitulares(Long id);

    public AsignacionTitularSuppv findTitularAsignadoRegistrado(Long idPersona, Long idSubsidio);

    public AsignacionTitularSuppv findNuevaTitularAsignadoRegistrado(String nroDocumento, Long idSubsidio);
}
