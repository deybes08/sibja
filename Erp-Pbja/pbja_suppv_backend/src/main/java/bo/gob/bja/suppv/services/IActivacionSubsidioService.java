package bo.gob.bja.suppv.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv.entities.ActivacionSubsidio;

public interface IActivacionSubsidioService {
    
    public List<ActivacionSubsidio> findAll();

    public ActivacionSubsidio findById(Long id);

    public ActivacionSubsidio save(ActivacionSubsidio activacionSubsidio);

    public void delete(Long id);

    public Page<ActivacionSubsidio> findByDescripcion(String buscar, Long idGestion, Pageable pageable);

    public ActivacionSubsidio findByEstado(String estado);
}
