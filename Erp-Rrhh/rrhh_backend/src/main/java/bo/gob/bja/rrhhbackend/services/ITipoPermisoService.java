package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.TipoPermiso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ITipoPermisoService {

    public List<TipoPermiso> findAll();

    public TipoPermiso findById(Long id);

    public TipoPermiso save(TipoPermiso tipoPermiso);

    public void delete(Long id);

    public Page<TipoPermiso> findByTipoPermisoAndDescripcion(String valor, Pageable pageable);
}
