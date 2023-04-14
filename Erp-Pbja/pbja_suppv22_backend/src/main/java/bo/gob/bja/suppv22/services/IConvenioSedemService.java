package bo.gob.bja.suppv22.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv22.entities.ConvenioSedem;

public interface IConvenioSedemService {
    
    public List<ConvenioSedem> findAll();

    public ConvenioSedem findById(Long id);

    public ConvenioSedem save(ConvenioSedem convenioSedem);

    public void delete(Long id);

    public Page<ConvenioSedem> findConveniosSedem(String descripcion,Pageable pageable); 
}
