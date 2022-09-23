package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.CronogramaReposicionPermiso;
import java.util.List;

public interface ICronogramaReposicionPermisoService {

    public CronogramaReposicionPermiso findById(Long id);

    public List<CronogramaReposicionPermiso> findByIdJustificacion(Long id);

    public CronogramaReposicionPermiso save(CronogramaReposicionPermiso cronogramaReposicionPermiso);

    public void delete(Long id);

}
