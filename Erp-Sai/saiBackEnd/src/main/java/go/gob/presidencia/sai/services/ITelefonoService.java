package go.gob.presidencia.sai.services;

import java.util.List;

import go.gob.presidencia.sai.entities.Telefono;

public interface ITelefonoService {
    
    public List<Telefono> findAll();

    public Telefono findById(Long id);

    public Telefono save(Telefono telefono);

    public void delete(Long id);
}
