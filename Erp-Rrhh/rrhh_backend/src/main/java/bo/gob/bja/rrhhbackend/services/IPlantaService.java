package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import bo.gob.bja.rrhhbackend.entities.FilePersonal;
import bo.gob.bja.rrhhbackend.entities.Planta;

public interface IPlantaService {
    
    public List<Planta> findAll();

    public Planta findById(Long id);

    public Planta save(Planta contrato);

    public void delete(Long id);
    
    public Page<Planta> findByFilePersonalOrderByEstadoDesc(FilePersonal filePersonal, Pageable pageable);

    public List<Planta> findByRutaRespladoIsNotNullAndFilePersonal(FilePersonal filePersonal);
}
