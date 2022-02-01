package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.presidencia.rrhhbackend.entities.FilePersonal;
import bo.gob.presidencia.rrhhbackend.entities.Planta;

public interface IPlantaService {
    
    public List<Planta> findAll();

    public Planta findById(Long id);

    public Planta save(Planta contrato);

    public void delete(Long id);
    
    public Page<Planta> findByFilePersonalOrderByEstadoDesc(FilePersonal filePersonal, Pageable pageable);
}
