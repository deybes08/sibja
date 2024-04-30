package bo.gob.bja.bancarizacion.services;

import java.util.List;

import bo.gob.bja.bancarizacion.entities.DetalleDesbancarizacion;

public interface IDetalleDesbancarizacionService {
    
    public List<DetalleDesbancarizacion> findAll();

	public DetalleDesbancarizacion findById(Long id);

	public DetalleDesbancarizacion save(DetalleDesbancarizacion detalleDesbancarizacion);

	public void delete(Long id);
}
