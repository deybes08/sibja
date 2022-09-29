package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.Justificacion;
import java.util.List;

public interface IJustificacionService {

    public List<Justificacion> findAll();

    public Justificacion findById(Long id);

    public Justificacion save(Justificacion justificacion);

    public void delete(Long id);
}
