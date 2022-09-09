package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.AsignacionCentroSalud;

public interface IAsignacionCentroSaludService {
    
    public List<AsignacionCentroSalud> findAll();

    public AsignacionCentroSalud findById(Long id);

    public AsignacionCentroSalud save(AsignacionCentroSalud asignacionCentroSalud);

    public void delete(Long id);
}
