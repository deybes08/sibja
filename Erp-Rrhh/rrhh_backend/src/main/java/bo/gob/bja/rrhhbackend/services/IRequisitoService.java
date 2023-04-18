package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.Requisito;

public interface IRequisitoService {
    
    public List<Requisito> findAll();

    public Requisito findById(Long id);

    public Requisito save(Requisito requisito);

    public void delete(Long id);

    public List<Requisito> findByEstadoTrue();

    public Page<Requisito> findByDescripcion(String descripcion, Pageable pageable);

    public List<Requisito> findByGestionSinAsignar(Long idGestion);
}
