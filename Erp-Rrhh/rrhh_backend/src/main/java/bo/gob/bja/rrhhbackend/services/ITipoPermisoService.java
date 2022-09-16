package bo.gob.bja.rrhhbackend.services;

import bo.gob.bja.rrhhbackend.entities.TipoPermiso;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ITipoPermisoService {

    public List<TipoPermiso> findAll();

    public TipoPermiso findById(Long id);
}
