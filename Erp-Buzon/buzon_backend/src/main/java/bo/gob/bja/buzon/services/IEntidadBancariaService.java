package bo.gob.bja.buzon.services;

import bo.gob.bja.buzon.entities.EntidadBancaria;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IEntidadBancariaService {
    
    public Page<EntidadBancaria> findAll(Pageable page);

    public EntidadBancaria findById(Long id);

    public EntidadBancaria save(EntidadBancaria entidadbancaria);

    public void delete(Long id);
    
    List<EntidadBancaria> findAllByOrderByDescripcionEntidadBancariaAsc();
}
