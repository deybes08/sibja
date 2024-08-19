package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.IItemMunicipioDao;
import bo.gob.bja.rrhhbackend.entities.ItemMunicipio;
import bo.gob.bja.rrhhbackend.services.IItemMunicipioService;

@Service
public class ItemMunicipioServiceImpl implements IItemMunicipioService{
    
    @Autowired
    private IItemMunicipioDao itemMunicipioDao;

    @Override
    @Transactional(readOnly = true)
    public List<ItemMunicipio> findAll() {
        return (List<ItemMunicipio>) itemMunicipioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public ItemMunicipio findById(Long id) {
        return itemMunicipioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public ItemMunicipio save(ItemMunicipio itemMunicipio) {
        return itemMunicipioDao.save(itemMunicipio);
    }

    @Override
    public List<ItemMunicipio> findByOrganigramaDetalleIdorganigramadetalle(Long IdOrganigramaDetalle) {
        return itemMunicipioDao.findByOrganigramaDetalleIdorganigramadetalle(IdOrganigramaDetalle);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        itemMunicipioDao.deleteById(id);
    }

    @Override
    public ItemMunicipio findByMemorandumIdMemorandum(Long idMemorandum) {
        return itemMunicipioDao.findByMemorandumIdMemorandum(idMemorandum);
    }

    @Override
    public void bajaItemMunicipio(Long idMemorandum, Long idMunicipio) {
        itemMunicipioDao.bajaItemMunicipio(idMemorandum, idMunicipio);
    }

    @Override
    public void altaItemMunicipio(Long idMemorandum, Long idMunicipio) {
        itemMunicipioDao.altaItemMunicipio(idMemorandum, idMunicipio);
    }
}
