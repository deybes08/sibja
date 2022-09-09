package bo.gob.bja.pbja.services;

import java.util.List;

import bo.gob.bja.pbja.entities.DetalleAutorizacionTitularSubsidio;

public interface IDetalleAutorizacionTitularSubsidioService {
    
    public List<DetalleAutorizacionTitularSubsidio> findAll();

    public DetalleAutorizacionTitularSubsidio findById(Long id);

    public DetalleAutorizacionTitularSubsidio save(DetalleAutorizacionTitularSubsidio detalleAutorizacionTitularSubsidio);

    public void delete(Long id);

    public DetalleAutorizacionTitularSubsidio findByIdSubsidioAndIdTitular(Long idsubsidio, Long idtitular);
}
