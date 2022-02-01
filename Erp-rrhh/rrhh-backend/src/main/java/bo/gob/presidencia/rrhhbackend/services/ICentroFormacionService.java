package bo.gob.presidencia.rrhhbackend.services;

import java.util.List;

import bo.gob.presidencia.rrhhbackend.entities.CentroFormacion;

public interface ICentroFormacionService {
    
    public List<CentroFormacion> findAll();

    public CentroFormacion findById(Long id);

    public CentroFormacion save(CentroFormacion centroFormacion);

    public void delete(Long id);
}
