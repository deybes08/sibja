package bo.gob.bja.correspondencia.services;

import java.util.List;

import bo.gob.bja.correspondencia.entities.Seguimiento;

public interface ISeguimientoService {
    
    public List<Seguimiento> findAll();

    public Seguimiento findById(Long id);

    public Seguimiento save(Seguimiento seguimiento);

    public void delete(Long id);
}
