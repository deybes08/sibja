package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.EdadGestacional;

public interface IEdadGestacionalService {
    
    public List<EdadGestacional> findAll();

    public EdadGestacional findById(Long id);

    public EdadGestacional save(EdadGestacional edadGestacional);

    public void delete(Long id);
}
