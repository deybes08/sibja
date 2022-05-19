package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.Paquete;

public interface IPaqueteService {
    public List<Paquete> findAll();

    public Paquete findById(Long id);

    public Paquete save(Paquete paquete);

    public void delete(Long id); 
}
