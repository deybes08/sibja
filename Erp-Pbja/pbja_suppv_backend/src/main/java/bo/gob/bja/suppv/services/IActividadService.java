package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.Actividad;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IActividadService {

    public List<Actividad> findAll();

    public Actividad findById(Long id);

    public Actividad save(Actividad actividad);

    public void delete(Long id);

    public Page<Actividad> findAllActividadWithPagination(String mes, String departamento, Pageable pageable, Long gestion,
            String tipoActividad);
}
