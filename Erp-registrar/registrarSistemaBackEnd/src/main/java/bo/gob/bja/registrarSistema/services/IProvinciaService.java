package bo.gob.bja.registrarSistema.services;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.Provincia;

public interface IProvinciaService {
    
    public List<Provincia> findAll();

    public Provincia findById(Long id);

    public Provincia save(Provincia provincia);

    public void delete(Long id);
}
