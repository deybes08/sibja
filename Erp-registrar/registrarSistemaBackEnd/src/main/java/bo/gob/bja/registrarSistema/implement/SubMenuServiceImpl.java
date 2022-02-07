package bo.gob.presidencia.registrarSistema.implement;

import java.util.List;

import bo.gob.presidencia.registrarSistema.dao.ISubMenuDao;
import bo.gob.presidencia.registrarSistema.entities.Menu;
import bo.gob.presidencia.registrarSistema.entities.SubMenu;
import bo.gob.presidencia.registrarSistema.services.ISubMenuService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SubMenuServiceImpl implements ISubMenuService{
     
  @Autowired
    private ISubMenuDao submenuDao;

    @Override
    @Transactional(readOnly = true)
    public List<SubMenu> findAll(){
        return (List<SubMenu>) submenuDao.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public SubMenu findById(Long id) {
        return submenuDao.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public SubMenu save(SubMenu submenu) {
        return submenuDao.save(submenu);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        submenuDao.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubMenu> findSubMenuMenu(Long idrol, Long idmenu){
        return submenuDao.findSubMenuMenu(idrol, idmenu);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubMenu> subMenuSinAsignar(Long idrol, Long idmenu){
        return submenuDao.subMenuSinAsignar(idrol, idmenu);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubMenu> subMenuAsignados(Long idrol, Long idmenu) {
        return submenuDao.subMenuAsignados(idrol, idmenu);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubMenu> subMenuUsuario(Long idusuario,String sigla, Long idmenu){
        return submenuDao.subMenuUsuario(idusuario, sigla, idmenu);
    }
}