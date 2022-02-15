package bo.gob.bja.registrarSistema.services;

import java.util.List;

import bo.gob.bja.registrarSistema.entities.CentroSalud;

public interface ICentroSaludService {
    
    public List<CentroSalud> findAll();

    public CentroSalud findById(Long id);

    public CentroSalud save(CentroSalud centroSalud);

    public void delete(Long id);
}
