package bo.gob.bja.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.bja.rrhhbackend.dao.ITipoMemorandumDao;
import bo.gob.bja.rrhhbackend.entities.TipoMemorandum;
import bo.gob.bja.rrhhbackend.services.ITipoMemorandumService;

@Service
public class TipoMemorandumServiceImpl implements ITipoMemorandumService{
    
    @Autowired
    private ITipoMemorandumDao tipoMemorandumDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoMemorandum> findAll(){
        return (List<TipoMemorandum>) tipoMemorandumDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoMemorandum findById(Long id) {
        return tipoMemorandumDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoMemorandum save(TipoMemorandum tipoMemorandum) {
        return tipoMemorandumDao.save(tipoMemorandum);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoMemorandumDao.deleteById(id);
    }

    @Override
    public List<TipoMemorandum> findTipoMemorandumByAdministrativos() {
        return tipoMemorandumDao.findTipoMemorandumByAdministrativos();
    }

    @Override
    public List<TipoMemorandum> findByEstadoTrueAndGrupoAsignacionTrueAndHabilitarParaMedicoTrue() {
        return tipoMemorandumDao.findByEstadoTrueAndGrupoAsignacionTrueAndHabilitarParaMedicoTrue();
    }

    @Override
    public List<TipoMemorandum> findByEstadoTrueAndGrupoAsignacionFalseAndHabilitarParaMedicoTrue() {
        return tipoMemorandumDao.findByEstadoTrueAndGrupoAsignacionFalseAndHabilitarParaMedicoTrue();
    }

    @Override
    public List<TipoMemorandum> findByEstadoTrueAndGrupoAsignacionTrueAndHabilitarParaAdministrativoTrue() {
        return tipoMemorandumDao.findByEstadoTrueAndGrupoAsignacionTrueAndHabilitarParaAdministrativoTrue();
    }

    @Override
    public List<TipoMemorandum> findByEstadoTrueAndGrupoAsignacionFalseAndHabilitarParaAdministrativoTrue() {
        return tipoMemorandumDao.findByEstadoTrueAndGrupoAsignacionFalseAndHabilitarParaAdministrativoTrue();
    }
}
