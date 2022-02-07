package bo.gob.bja.correspondencia.services;

import java.util.List;

import bo.gob.bja.correspondencia.entities.DetalleAgrupacion;

public interface IDetalleAgrupacionService {
    
    public List<DetalleAgrupacion> findAll();

    public DetalleAgrupacion findById(Long id);

    public DetalleAgrupacion save(DetalleAgrupacion detalleAgrupacion);

    public void delete(Long id);
}
