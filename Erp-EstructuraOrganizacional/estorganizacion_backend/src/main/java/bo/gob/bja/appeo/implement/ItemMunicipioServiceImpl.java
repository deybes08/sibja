package bo.gob.bja.appeo.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.appeo.dao.IItemMunicipioDao;
import bo.gob.bja.appeo.entities.ItemMunicipio;
import bo.gob.bja.appeo.entities.Memorandum;
import bo.gob.bja.appeo.entities.Municipio;
import bo.gob.bja.appeo.services.IItemMunicipioService;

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
    public ItemMunicipio dataItemMunicipio(Long idMemorandum, Long idMunicipio) {
        System.out.println("idMemorandummmmmmmmmmmmm: " + idMemorandum + "idMunicipiooooooooooooooo:" + idMunicipio);
        return itemMunicipioDao.dataItemMunicipio(idMemorandum, idMunicipio);
    }
}
