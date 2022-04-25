package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.GrupoFamilia;

public interface IGrupoFamiliaService {
    
    public List<GrupoFamilia> findAll();

    public GrupoFamilia findById(Long id);

    public GrupoFamilia save(GrupoFamilia grupoFamilia);

    public void delete(Long id);
}
