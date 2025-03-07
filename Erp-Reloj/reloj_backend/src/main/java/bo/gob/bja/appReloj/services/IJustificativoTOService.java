package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.JustificativoTO;

public interface IJustificativoTOService {
    
    public List<JustificativoTO> findAll();

    public JustificativoTO findById(Long id);

    public JustificativoTO save(JustificativoTO justificativoTO);

    public void delete(Long id);

    public List<JustificativoTO> listJustificativoSolicitados(Long id);
}
