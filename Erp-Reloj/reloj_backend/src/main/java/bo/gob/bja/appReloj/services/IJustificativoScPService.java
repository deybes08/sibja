package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.JustificativoScP;

public interface IJustificativoScPService {
    
    public List<JustificativoScP> findAll();

    public JustificativoScP findById(Long id);

    public JustificativoScP save(JustificativoScP justificativoScP);

    public void delete(Long id);

    public List<JustificativoScP> listJustificativoSolicitados(Long id);
}
