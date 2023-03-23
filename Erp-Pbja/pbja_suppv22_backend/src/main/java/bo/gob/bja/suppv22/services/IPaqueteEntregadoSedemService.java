package bo.gob.bja.suppv22.services;

import java.util.List;

import bo.gob.bja.suppv22.entities.PaqueteEntregadoSedem;

public interface IPaqueteEntregadoSedemService {
    
    public List<PaqueteEntregadoSedem> findAll();

    public PaqueteEntregadoSedem findById(Long id);

    public PaqueteEntregadoSedem save(PaqueteEntregadoSedem paqueteEntregadoSedem);

    public void delete(Long id);

    public PaqueteEntregadoSedem findByNroDistribucion(Long idNroDistribucion);
}
