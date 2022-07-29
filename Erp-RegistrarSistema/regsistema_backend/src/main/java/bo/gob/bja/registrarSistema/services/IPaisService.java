package bo.gob.bja.registrarSistema.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.registrarSistema.entities.Pais;

public interface IPaisService {
    
    public List<Pais> findAll();

    public Pais findById(Long id);

    public Pais save(Pais pais);

    public void delete(Long id);

    public Page<Pais> findByDescripcion(String descripcion, Pageable pageable);

    public List<Pais> findByEstadoTrue();
}
