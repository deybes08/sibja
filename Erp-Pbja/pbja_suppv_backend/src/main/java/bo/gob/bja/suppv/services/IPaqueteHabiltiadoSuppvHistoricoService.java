package bo.gob.bja.suppv.services;

import java.util.List;

import bo.gob.bja.suppv.entities.PaqueteHabiltiadoSuppvHistorico;

public interface IPaqueteHabiltiadoSuppvHistoricoService {
    
    public List<PaqueteHabiltiadoSuppvHistorico> findAll();

    public PaqueteHabiltiadoSuppvHistorico findById(Long id);

    public PaqueteHabiltiadoSuppvHistorico save(PaqueteHabiltiadoSuppvHistorico paqueteHabiltiadoSuppvHistorico);

    public void delete(Long id);

    public List<PaqueteHabiltiadoSuppvHistorico> findPaquetesByPersonaPostgres(Long id);

    public List<PaqueteHabiltiadoSuppvHistorico> findPaquetesByUsuario(String usuario);
}
