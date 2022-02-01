package bo.gob.presidencia.registrarSistema.implement;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import bo.gob.presidencia.registrarSistema.dao.IMenuDao;
import bo.gob.presidencia.registrarSistema.entities.Menu;
import bo.gob.presidencia.registrarSistema.entities.Sistema;
import bo.gob.presidencia.registrarSistema.services.IMenuService;

@Service
public class MenuServiceImpl implements IMenuService{
    @Autowired
    private IMenuDao menuDao;
    
    @Override
    @Transactional(readOnly = true)
    public List<Menu> findAll(){
        return (List<Menu>) menuDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Menu findById(Long id) {
        return menuDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public Menu save(Menu menu) {
        return menuDao.save(menu);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        menuDao.deleteById(id);
    }
   
    @Override
    @Transactional(readOnly = true)
    public List<Menu> findMenu(Long idrol) {
        return menuDao.findMenu(idrol);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Menu> findByTitle(String title) {
        return menuDao.findByTitle(title);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Menu> findMenuUsuario(Long idusuario, String sigla) {
        return (List<Menu>) menuDao.findMenuUsuario(idusuario,sigla);
    }

    
    @Override
    @Transactional(readOnly = true)
    public List<Menu> findBySistema(Sistema sistema) {
        return menuDao.findBySistema(sistema);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Menu> findBySistemaAndEstadoTrue(Sistema sistema) {
        return menuDao.findBySistemaAndEstadoTrue(sistema);
    }
}