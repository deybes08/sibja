package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.Inscripcion;

public interface IInscripcionService {
    
    public List<Inscripcion> findAll();

    public Inscripcion findById(Long id);

    public Inscripcion save(Inscripcion inscripcion);

    public void delete(Long id);
}
