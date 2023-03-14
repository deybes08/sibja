package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.EntregaPaquete;

public interface IEntregaPaqueteService {
    
    public List<EntregaPaquete> findAll();

    public EntregaPaquete findById(Long id);

    public EntregaPaquete save(EntregaPaquete entregaPaquete);

    public void delete(Long id);

    public EntregaPaquete findByPaqueteHabilitado(Long idPaqueteHabilitado);
}
