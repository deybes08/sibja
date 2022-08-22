package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.DetalleCausa;
import bo.gob.bja.pbja.entities.Causa;

public interface IDetalleCausaService {

    public List<DetalleCausa> findAll();

    public DetalleCausa findById(Long id);

    public DetalleCausa save(DetalleCausa detalleCausa);

    public void delete(Long id);
    
    public List<DetalleCausa> findByCausa(Causa causa);

    public DetalleCausa devDetalleCausaPorSubsidio(Long idSubsidio);
}
