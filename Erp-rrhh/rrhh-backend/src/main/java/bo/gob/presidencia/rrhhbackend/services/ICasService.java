package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.presidencia.rrhhbackend.entities.Cas;
import bo.gob.presidencia.rrhhbackend.entities.FilePersonal;

public interface ICasService {
    
    public List<Cas> findAll();

    public Cas findById(Long id);

    public Cas save(Cas cas);

    public void delete(Long id);

    public Page<Cas> findByCasAndFilePersonal(String codigo, Long idFilePersonal, Pageable pageable);

    public Cas findByFilePersonalAndEstadoTrue(FilePersonal filePersonal);
}
