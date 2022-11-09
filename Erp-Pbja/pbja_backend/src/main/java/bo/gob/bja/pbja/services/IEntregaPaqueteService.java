package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.EntregaPaquete;

public interface IEntregaPaqueteService {
    
    public List<EntregaPaquete> findAll();

    public EntregaPaquete findById(Long id);

    public EntregaPaquete save(EntregaPaquete entregaPaquete);

    public void delete(Long id);

    public EntregaPaquete findByPaqueteHabilitado(Long idPaqueteHabilitado);
}
