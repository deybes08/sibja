package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.Compensacion;

public interface ICompensacionService {
    
    public List<Compensacion> findAll();

    public Compensacion findById(Long id);

    public Compensacion save(Compensacion compensacion);

    public void delete(Long id);

    public List<Compensacion> detalleByIdCompensacion(Long id);
}
