package bo.gob.bja.registrarSistema.services;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.Municipio;

public interface IMunicipioService {
    
    public List<Municipio> findAll();

    public Municipio findById(Long id);

    public Municipio save(Municipio municipio);

    public void delete(Long id);
}
