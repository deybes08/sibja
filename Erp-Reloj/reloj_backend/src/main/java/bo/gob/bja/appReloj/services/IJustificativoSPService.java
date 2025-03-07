package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.JustificativoSP;

public interface IJustificativoSPService {
    
    public List<JustificativoSP> findAll();

    public JustificativoSP findById(Long id);

    public JustificativoSP save(JustificativoSP justificativoSP);

    public void delete(Long id);

    public List<JustificativoSP> listJustificativoSolicitados(Long id);
}
