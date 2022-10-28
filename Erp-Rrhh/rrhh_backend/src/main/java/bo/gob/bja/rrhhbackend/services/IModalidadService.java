package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.Modalidad;

public interface IModalidadService {
    
    public List<Modalidad> findAll();

    public Modalidad findById(Long id);

    public Modalidad save(Modalidad modalidad);

    public void delete(Long id);

    public Page<Modalidad> findByDescripcion(String descripcion, Pageable pageable);

    public List<Modalidad> findByEstadoTrue();
}
