package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.CausaAutorizacionSubsidio;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ICausaAutorizacionSubsidioService {
    
    public List<CausaAutorizacionSubsidio> findAll();

    public CausaAutorizacionSubsidio findById(Long id);

    public CausaAutorizacionSubsidio save(CausaAutorizacionSubsidio causaAutorizacionSubsidio);

    public void delete(Long id);

    public Page<CausaAutorizacionSubsidio> findAllCausaAutorizacionSubsidiosWithPagination(String descripcion,Pageable pageable); 

}
