package bo.gob.bja.appReloj.services;

import java.util.List;

import bo.gob.bja.appReloj.entitiesSecondary.Justificativo;

public interface IJustificativoService {
    
    public List<Justificativo> findAll();

    public Justificativo findById(Long id);

    public Justificativo save(Justificativo justificativo);

    public void delete(Long id);

    public List<Justificativo> listJustificativoSolicitados(Long id);
}
