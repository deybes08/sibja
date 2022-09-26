package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.RevisionPermiso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IRevisionPermisoService {

    public Page<RevisionPermiso> findAll(Pageable pageable);

    public RevisionPermiso findById(Long id);

    public RevisionPermiso save(RevisionPermiso permisoEspecial);

    public void delete(Long id);

    public RevisionPermiso findByIdJustificacion(Long id);
}
