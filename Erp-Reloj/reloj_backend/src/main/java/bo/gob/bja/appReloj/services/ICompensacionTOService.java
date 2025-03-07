package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.CompensacionTO;

public interface ICompensacionTOService {
    
    public List<CompensacionTO> findAll();

    public CompensacionTO findById(Long id);

    public CompensacionTO save(CompensacionTO compensacionTO);

    public void delete(Long id);

    public List<CompensacionTO> detalleByIdCompensacion(Long id);
}
