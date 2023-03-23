package bo.gob.bja.suppv22.services;

import java.util.List;

import bo.gob.bja.suppv22.entities.EntregaPaquete;

public interface IEntregaPaqueteService {
    
    public List<EntregaPaquete> findAll();

    public EntregaPaquete findById(Long id);

    public EntregaPaquete save(EntregaPaquete entregaPaquete);

    public void delete(Long id);

    public EntregaPaquete findByPaqueteHabilitado(Long idPaqueteHabilitado);
}
