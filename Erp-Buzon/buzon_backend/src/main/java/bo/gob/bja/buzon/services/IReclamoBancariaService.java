package bo.gob.bja.buzon.services;

import bo.gob.bja.buzon.entities.ReclamoBancaria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IReclamoBancariaService {
    
    public Page<ReclamoBancaria> findAll(Pageable pageable);

    public ReclamoBancaria findById(Long id);

    public ReclamoBancaria save(ReclamoBancaria reclamobancaria);

    public void delete(Long id);
    
}
