package bo.gob.bja.buzon.services;

import bo.gob.bja.buzon.entities.ReclamoPuntoSedem;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IReclamoPuntoSedemService {
    
    public Page<ReclamoPuntoSedem> findAll(Pageable pageable);

    public ReclamoPuntoSedem findById(Long id);

    public ReclamoPuntoSedem save(ReclamoPuntoSedem reclamopuntosedem);

    public void delete(Long id);
    
}
