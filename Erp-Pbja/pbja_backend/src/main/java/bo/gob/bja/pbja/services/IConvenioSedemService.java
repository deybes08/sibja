package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.ConvenioSedem;

public interface IConvenioSedemService {
    
    public List<ConvenioSedem> findAll();

    public ConvenioSedem findById(Long id);

    public ConvenioSedem save(ConvenioSedem convenioSedem);

    public void delete(Long id);
}
