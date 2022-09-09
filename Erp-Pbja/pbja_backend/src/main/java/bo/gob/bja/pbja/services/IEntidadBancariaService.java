package bo.gob.bja.pbja.services;

import bo.gob.bja.pbja.entities.EntidadBancaria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IEntidadBancariaService {
    
    public Page<EntidadBancaria> findAll(Pageable page);

    public EntidadBancaria findById(Long id);

    public EntidadBancaria save(EntidadBancaria entidadbancaria);

    public void delete(Long id);
}
