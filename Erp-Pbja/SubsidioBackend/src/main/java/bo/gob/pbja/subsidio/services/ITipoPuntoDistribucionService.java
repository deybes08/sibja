package bo.gob.pbja.subsidio.services;

import java.util.List;

import bo.gob.pbja.subsidio.entities.TipoPuntoDistribucion;

public interface ITipoPuntoDistribucionService {
    
    public List<TipoPuntoDistribucion> findAll();

    public TipoPuntoDistribucion findById(Long id);

    public TipoPuntoDistribucion save(TipoPuntoDistribucion TipoPuntoDistribucion);

    public void delete(Long id);
}
