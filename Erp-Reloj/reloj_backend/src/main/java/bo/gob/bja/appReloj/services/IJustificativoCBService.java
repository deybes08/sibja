package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.JustificativoCB;

public interface IJustificativoCBService {
    
    public List<JustificativoCB> findAll();

    public JustificativoCB findById(Long id);

    public JustificativoCB save(JustificativoCB justificativoCB);

    public void delete(Long id);

    public List<JustificativoCB> listJustificativoSolicitados(Long id);
}
