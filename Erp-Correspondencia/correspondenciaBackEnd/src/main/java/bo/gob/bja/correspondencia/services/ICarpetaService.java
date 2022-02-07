package bo.gob.presidencia.correspondencia.services;

import java.util.List;

import bo.gob.presidencia.correspondencia.entities.Carpeta;

public interface ICarpetaService {
    
    public List<Carpeta> findAll();

    public Carpeta findById(Long id);

    public Carpeta save(Carpeta carpeta);

    public void delete(Long id);
}
