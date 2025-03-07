package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.TipoBoleta;

public interface ITipoBoletaService {
    
    public List<TipoBoleta> findAll();

    public TipoBoleta findById(Long id);

    public TipoBoleta save(TipoBoleta tipoBoleta);

    public void delete(Long id);

    public List<TipoBoleta> findByEstadoTrue();
}
