package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.presidencia.rrhhbackend.entities.ComisionEstudio;

public interface IComisionEstudioService {
    
    public List<ComisionEstudio> findAll();

    public ComisionEstudio findById(Long id);

    public ComisionEstudio save(ComisionEstudio comisionEstudio);

    public void delete(Long id);

    public Page<ComisionEstudio> findByFilePersonalIdFilePersonal(Long idFilePersonal, Pageable pageable);
}
