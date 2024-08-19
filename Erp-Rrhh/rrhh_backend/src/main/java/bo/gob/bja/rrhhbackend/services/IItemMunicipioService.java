package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.ItemMunicipio;

public interface IItemMunicipioService {
    
    public List<ItemMunicipio> findAll();
    
    public ItemMunicipio findById(Long id);
    
    public ItemMunicipio save(ItemMunicipio itemMunicipio);

    public void delete(Long id);

    public List<ItemMunicipio> findByOrganigramaDetalleIdorganigramadetalle(Long IdOrganigramaDetalle);

    public ItemMunicipio findByMemorandumIdMemorandum(Long idMemorandum);

    public void bajaItemMunicipio(Long idMemorandum, Long idMunicipio);

    public void altaItemMunicipio(Long idMemorandum, Long idMunicipio);
}
