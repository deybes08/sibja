package bo.gob.pbja.subsidio.services;

import java.util.List;

import bo.gob.pbja.subsidio.entities.ConvenioSedem;

public interface IConvenioSedemService {
    
    public List<ConvenioSedem> findAll();

    public ConvenioSedem findById(Long id);

    public ConvenioSedem save(ConvenioSedem convenioSedem);

    public void delete(Long id);
}
