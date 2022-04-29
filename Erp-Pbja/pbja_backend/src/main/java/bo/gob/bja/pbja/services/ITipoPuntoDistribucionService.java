package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.TipoPuntoDistribucion;

public interface ITipoPuntoDistribucionService {
    
    public List<TipoPuntoDistribucion> findAll();

    public TipoPuntoDistribucion findById(Long id);

    public TipoPuntoDistribucion save(TipoPuntoDistribucion TipoPuntoDistribucion);

    public void delete(Long id);
}
