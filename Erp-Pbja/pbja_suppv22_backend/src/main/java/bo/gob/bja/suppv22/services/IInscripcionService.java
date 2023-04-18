package bo.gob.bja.suppv22.services;

import java.util.List;

import bo.gob.bja.suppv22.entities.Inscripcion;

public interface IInscripcionService {
    
    public List<Inscripcion> findAll();

    public Inscripcion findById(Long id);

    public Inscripcion save(Inscripcion inscripcion);

    public void delete(Long id);
}
