package bo.gob.bja.pbja.services;

import bo.gob.bja.pbja.entities.Reclamo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IReclamoService {

    public Page<Reclamo> findAll(Pageable pageable);

    public Reclamo findById(Long id);

    public Reclamo save(Reclamo reclamo);

    public void delete(Long id);
    
    public Page<Reclamo> findByUsuario(int idUsuario, Pageable pageable);
}
