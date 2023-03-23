package bo.gob.bja.suppv22.services;

import java.util.List;

import bo.gob.bja.suppv22.entities.DetallePaquete;
import bo.gob.bja.suppv22.entities.Paquete;

public interface IDetallePaqueteService {

    public List<DetallePaquete> findAll();

    public DetallePaquete findById(Long id);

    public DetallePaquete save(DetallePaquete detallePaquete);

    public void delete(Long id);
    
    public List<DetallePaquete> findByPaquete(Paquete paquete);
}
