package bo.gob.presidencia.correspondencia.services;

import java.util.List;

import bo.gob.presidencia.correspondencia.entities.DetalleAgrupacion;

public interface IDetalleAgrupacionService {
    
    public List<DetalleAgrupacion> findAll();

    public DetalleAgrupacion findById(Long id);

    public DetalleAgrupacion save(DetalleAgrupacion detalleAgrupacion);

    public void delete(Long id);
}
