package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.PermisoEspecial;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IPermisoEspecialService {

    public Page<PermisoEspecial> findAll(Pageable pageable);

    public PermisoEspecial findById(Long id);

    public PermisoEspecial save(PermisoEspecial permisoEspecial);

    public void delete(Long id);

}
