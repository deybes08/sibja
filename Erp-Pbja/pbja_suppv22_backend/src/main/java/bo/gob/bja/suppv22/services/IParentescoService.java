package bo.gob.bja.suppv22.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.suppv22.entities.Parentesco;

public interface IParentescoService {
 
    public List<Parentesco> findAll();

    public Parentesco findById(Long id);

    public Parentesco save(Parentesco parentesco);

    public void delete(Long id);

    public Page<Parentesco> findParentescos(String descripcion,Pageable pageable);
}
