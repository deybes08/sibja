package bo.gob.bja.suppv22.services;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv22.entities.CausaAutorizacionSubsidio;

public interface ICausaAutorizacionSubsidioService {
    
    public List<CausaAutorizacionSubsidio> findAll();

    public CausaAutorizacionSubsidio findById(Long id);

    public CausaAutorizacionSubsidio save(CausaAutorizacionSubsidio causaAutorizacionSubsidio);

    public void delete(Long id);

    public Page<CausaAutorizacionSubsidio> findAllCausaAutorizacionSubsidiosWithPagination(String descripcion,Pageable pageable); 

}
