package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.CompensacionSP;

public interface ICompensacionSPService {
    
    public List<CompensacionSP> findAll();

    public CompensacionSP findById(Long id);

    public CompensacionSP save(CompensacionSP compensacionSP);

    public void delete(Long id);

    public List<CompensacionSP> detalleByIdCompensacion(Long id);
}
