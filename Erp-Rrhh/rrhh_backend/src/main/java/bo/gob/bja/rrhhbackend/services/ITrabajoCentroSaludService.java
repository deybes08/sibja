package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.TrabajoCentroSalud;

public interface ITrabajoCentroSaludService {
    
    public List<TrabajoCentroSalud> findAll();

    public TrabajoCentroSalud findById(Long id);

    public TrabajoCentroSalud save(TrabajoCentroSalud trabajoCentroSalud);

    public void delete(Long id);

    public List<TrabajoCentroSalud> findCentroSaludAsignados(Long idAsignacionCentroSalud);
}
