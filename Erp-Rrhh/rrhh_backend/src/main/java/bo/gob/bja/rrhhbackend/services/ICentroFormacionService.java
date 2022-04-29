package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.CentroFormacion;

public interface ICentroFormacionService {
    
    public List<CentroFormacion> findAll();

    public CentroFormacion findById(Long id);

    public CentroFormacion save(CentroFormacion centroFormacion);

    public void delete(Long id);
}
