package bo.gob.bja.bancarizacion.services;

import java.util.List;

import bo.gob.bja.bancarizacion.entities.MotivoDesbancarizacion;

public interface IMotivoDesbancarizacionService {
    
    public List<MotivoDesbancarizacion> findAll();

	public MotivoDesbancarizacion findById(Long id);

	public MotivoDesbancarizacion save(MotivoDesbancarizacion motivoDesbancarizacion);

	public void delete(Long id);

	public List<MotivoDesbancarizacion> findMotivo(String motivo);

	public List<MotivoDesbancarizacion> findByEstadoTrue();
}
