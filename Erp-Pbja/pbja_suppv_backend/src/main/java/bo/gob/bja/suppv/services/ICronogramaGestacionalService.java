package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.CronogramaGestacional;
import bo.gob.bja.suppv.entities.Subsidio;

public interface ICronogramaGestacionalService {
    
    public List<CronogramaGestacional> findAll();

    public CronogramaGestacional findById(Long id);

    public CronogramaGestacional save(CronogramaGestacional cronogramaGestacional);

    public void delete(Long id);
    
    public List<CronogramaGestacional> findRangoPaquete(Long id);

    public CronogramaGestacional findBySubsidioAndNroPaquete(Subsidio subsidio, Integer nroPaquete);
}
