package bo.gob.presidencia.rrhhbackend.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.rrhhbackend.dao.ITipoHorarioDao;
import bo.gob.presidencia.rrhhbackend.entities.TipoHorario;
import bo.gob.presidencia.rrhhbackend.services.ITipoHorarioService;

@Service
public class TipoHorarioServiceImpl implements ITipoHorarioService{
    
    @Autowired
    private ITipoHorarioDao tipoHorarioDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<TipoHorario> findAll(){
        return (List<TipoHorario>) tipoHorarioDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public TipoHorario findById(Long id) {
        return tipoHorarioDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public TipoHorario save(TipoHorario tipoHorario) {
        return tipoHorarioDao.save(tipoHorario);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        tipoHorarioDao.deleteById(id);
    }
}
