package bo.gob.bja.suppv22.services;

import java.util.List;

import bo.gob.bja.suppv22.entities.SucursalSedem;

public interface ISucursalSedemService {
    
    public List<SucursalSedem> findAll();

    public SucursalSedem findById(Long id);

    public SucursalSedem save(SucursalSedem TipoPuntoDistribucion);

    public void delete(Long id);

    public SucursalSedem findByCodigoPuntoDistribucion(String codigo);
}
