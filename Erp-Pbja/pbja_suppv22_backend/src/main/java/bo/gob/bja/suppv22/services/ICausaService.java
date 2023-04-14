package bo.gob.bja.suppv22.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv22.entities.Causa;

public interface ICausaService {

    public List<Causa> findAll();

    public Causa findById(Long id);

    public Causa save(Causa causa);

    public void delete(Long id);
    
    public Page<Causa> findAllCausasWithPagination(String descripcion,Pageable pageable); 

    public List<Causa> findByEstadoTrue();
}
