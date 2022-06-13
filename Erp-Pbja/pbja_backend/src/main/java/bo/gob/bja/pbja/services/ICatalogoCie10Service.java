package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.CatalogoCie10;

public interface ICatalogoCie10Service {
    
    public List<CatalogoCie10> findAll();

    public CatalogoCie10 findById(Long id);

    public CatalogoCie10 save(CatalogoCie10 catalogoCie10);

    public void delete(Long id);
}
