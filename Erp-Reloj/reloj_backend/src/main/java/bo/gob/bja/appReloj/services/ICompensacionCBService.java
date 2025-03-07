package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.CompensacionCB;

public interface ICompensacionCBService {
    
    public List<CompensacionCB> findAll();

    public CompensacionCB findById(Long id);

    public CompensacionCB save(CompensacionCB compensacionCB);

    public void delete(Long id);

    public List<CompensacionCB> detalleByIdCompensacion(Long id);
}
