package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.presidencia.rrhhbackend.entities.Oficina;
import bo.gob.presidencia.rrhhbackend.entities.Piso;

public interface IOficinaService {
    
    public List<Oficina> findAll();

    public Oficina findById(Long id);

    public Oficina save(Oficina oficina);

    public void delete(Long id);

    public Page<Oficina> findByPisoAndEstadoTrue(Piso piso, Pageable pageable);

    public List<Oficina> findByPisoAndEstadoTrue(Piso piso);
}
