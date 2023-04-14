package bo.gob.bja.suppv22.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.suppv22.dao.ICatalogoCie10Dao;
import bo.gob.bja.suppv22.entities.CatalogoCie10;
import bo.gob.bja.suppv22.services.ICatalogoCie10Service;

@Service
public class CatalogoCie10ServiceImpl implements ICatalogoCie10Service{
    
    @Autowired
    private ICatalogoCie10Dao catalogoCie10Dao;
    
    @Override
    @Transactional(readOnly = true)
    public List<CatalogoCie10> findAll(){
        return (List<CatalogoCie10>) catalogoCie10Dao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public CatalogoCie10 findById(Long id) {
        return catalogoCie10Dao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public CatalogoCie10 save(CatalogoCie10 catalogoCie10) {
        return catalogoCie10Dao.save(catalogoCie10);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        catalogoCie10Dao.deleteById(id);
    }
}
