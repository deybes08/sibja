package bo.gob.bja.suppv.services;

import bo.gob.bja.suppv.entities.Ampliacion;
import java.awt.image.BufferedImage;
import java.util.List;

public interface IAmpliacionService {

    public List<Ampliacion> findAll();

    public Ampliacion findById(Long id);

    public Ampliacion save(Ampliacion ampliacion);

    public void delete(Long id);
    
    public BufferedImage redimension(BufferedImage imagen, int width, int height);
    
    public List<Ampliacion> findByIdPaquete(Long id);
}
