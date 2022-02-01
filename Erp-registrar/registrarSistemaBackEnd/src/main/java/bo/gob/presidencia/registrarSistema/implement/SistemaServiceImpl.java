package bo.gob.presidencia.registrarSistema.implement;

import java.util.List;

import bo.gob.presidencia.registrarSistema.dao.ISistemaDao;
import bo.gob.presidencia.registrarSistema.entities.Sistema;
import bo.gob.presidencia.registrarSistema.services.ISistemaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SistemaServiceImpl implements ISistemaService {
    
    @Autowired
    private ISistemaDao sistemaDao;

    @Override
    @Transactional(readOnly = true)
    public List<Sistema> findAll() {
        return (List<Sistema>) sistemaDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Sistema findById(Long id) {
        return sistemaDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Sistema save(Sistema sistema) {
        return sistemaDao.save(sistema);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        sistemaDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Sistema> findByUsuario(Long idusuario) {
        return sistemaDao.findByUsuario(idusuario);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Sistema> findByActivoTrue() {
        return sistemaDao.findByActivoTrue();
    }
}