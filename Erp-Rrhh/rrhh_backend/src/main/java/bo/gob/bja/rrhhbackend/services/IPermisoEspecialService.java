package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import java.util.List;

public interface IPermisoEspecialService {

    public List<PermisoEspecial> findAll(Integer mes, Long id);

    public PermisoEspecial findById(Long id);

    public PermisoEspecial save(PermisoEspecial permisoEspecial);

    public void delete(Long id);

}
