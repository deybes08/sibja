package bo.gob.bja.appeo.services;

import java.util.List;

import bo.gob.bja.appeo.entities.ItemMunicipio;
import bo.gob.bja.appeo.entities.Memorandum;
import bo.gob.bja.appeo.entities.Municipio;

public interface IItemMunicipioService {
    
    public List<ItemMunicipio> findAll();
    
    public ItemMunicipio findById(Long id);
    
    public ItemMunicipio save(ItemMunicipio itemMunicipio);

    public void delete(Long id);

    public List<ItemMunicipio> findByOrganigramaDetalleIdorganigramadetalle(Long IdOrganigramaDetalle);

    public ItemMunicipio findByMemorandumIdMemorandum(Long idMemorandum);

    public ItemMunicipio dataItemMunicipio(Long idMemorandum, Long idMunicipio);
}
