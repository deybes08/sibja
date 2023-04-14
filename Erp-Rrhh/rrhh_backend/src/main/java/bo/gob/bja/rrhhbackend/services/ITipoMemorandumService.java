package bo.gob.bja.rrhhbackend.services;

import java.util.List;

import bo.gob.bja.rrhhbackend.entities.TipoMemorandum;

public interface ITipoMemorandumService {
    
    public List<TipoMemorandum> findAll();

    public TipoMemorandum findById(Long id);

    public TipoMemorandum save(TipoMemorandum tipoMemorandum);

    public void delete(Long id);

    public List<TipoMemorandum> findTipoMemorandumByAdministrativos();

    public List<TipoMemorandum> findByEstadoTrueAndGrupoAsignacionTrueAndHabilitarParaMedicoTrue();

    public List<TipoMemorandum> findByEstadoTrueAndGrupoAsignacionFalseAndHabilitarParaMedicoTrue();

    public List<TipoMemorandum> findByEstadoTrueAndGrupoAsignacionTrueAndHabilitarParaAdministrativoTrue();

    public List<TipoMemorandum> findByEstadoTrueAndGrupoAsignacionFalseAndHabilitarParaAdministrativoTrue();
}
