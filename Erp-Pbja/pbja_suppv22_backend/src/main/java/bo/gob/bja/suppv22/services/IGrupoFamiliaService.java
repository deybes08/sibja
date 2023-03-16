package bo.gob.bja.suppv22.services;

import java.util.List;

import bo.gob.bja.suppv22.entities.GrupoFamilia;

public interface IGrupoFamiliaService {
    
    public List<GrupoFamilia> findAll();

    public GrupoFamilia findById(Long id);

    public GrupoFamilia save(GrupoFamilia grupoFamilia);

    public void delete(Long id);
}
