package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.MotivoEdicionPaquete;

public interface IMotivoEdicionPaqueteService {
    
    public List<MotivoEdicionPaquete> findAll();

    public MotivoEdicionPaquete findById(Long id);

    public MotivoEdicionPaquete save(MotivoEdicionPaquete motivoEdicionPaquete);

    public void delete(Long id);
}
