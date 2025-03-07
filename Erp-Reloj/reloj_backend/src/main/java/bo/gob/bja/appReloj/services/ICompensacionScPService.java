package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.CompensacionScP;

public interface ICompensacionScPService {
    
    public List<CompensacionScP> findAll();

    public CompensacionScP findById(Long id);

    public CompensacionScP save(CompensacionScP compensacionScP);

    public void delete(Long id);

    public List<CompensacionScP> detalleByIdCompensacion(Long id);
}
