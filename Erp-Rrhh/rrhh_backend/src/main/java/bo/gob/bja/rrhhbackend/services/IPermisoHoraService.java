package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.PermisoHora;
import java.util.List;

public interface IPermisoHoraService {

    public List<PermisoHora> findByIdJustificacion(Long id);

    public PermisoHora save(PermisoHora permisoHora);

    public void delete(Long id);
}
