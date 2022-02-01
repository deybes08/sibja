package bo.gob.presidencia.correspondencia.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.presidencia.correspondencia.entities.Proceso;

public interface IProcesoService {
    
    public List<Proceso> findAll();

    public Proceso findById(Long id);

    public Proceso save(Proceso proceso);

    public void delete(Long id);

    public Page<Proceso> buscarProceso(String proceso, Pageable pageable);
}
