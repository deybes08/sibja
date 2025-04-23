package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.PuntoDistribucionHistorico;

public interface IPuntoDistribucionHistoricoService {
    
    public List<PuntoDistribucionHistorico> findAll();

    public PuntoDistribucionHistorico findById(Long id);

    public PuntoDistribucionHistorico save(PuntoDistribucionHistorico puntoDistribucionHistorico);

    public void delete(Long id);
}
