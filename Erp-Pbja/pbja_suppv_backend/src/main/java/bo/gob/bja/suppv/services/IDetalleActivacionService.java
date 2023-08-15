package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.DetalleActivacion;

public interface IDetalleActivacionService {
    
    public List<DetalleActivacion> findAll();

    public DetalleActivacion findById(Long id);

    public DetalleActivacion save(DetalleActivacion detalleActivacion);

    public void delete(Long id);
}
