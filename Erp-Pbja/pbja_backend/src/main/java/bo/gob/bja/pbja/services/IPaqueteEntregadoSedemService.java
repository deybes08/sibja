package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.PaqueteEntregadoSedem;

public interface IPaqueteEntregadoSedemService {
    
    public List<PaqueteEntregadoSedem> findAll();

    public PaqueteEntregadoSedem findById(Long id);

    public PaqueteEntregadoSedem save(PaqueteEntregadoSedem paqueteEntregadoSedem);

    public void delete(Long id);

    public PaqueteEntregadoSedem findByNroDistribucion(Long idNroDistribucion);
}
