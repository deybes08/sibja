package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.Genero;

public interface IGeneroService {
    
    public List<Genero> findAll();

    public Genero findById(Long id);

    public Genero save(Genero genero);

    public void delete(Long id);
}
