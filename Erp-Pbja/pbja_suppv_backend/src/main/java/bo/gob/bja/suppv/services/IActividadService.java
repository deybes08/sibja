package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.Actividad;
import java.util.List;

public interface IActividadService {

    public List<Actividad> findAll();

    public Actividad findById(Long id);

    public Actividad save(Actividad actividad);

    public void delete(Long id);
}
