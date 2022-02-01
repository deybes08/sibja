package bo.gob.presidencia.registrarSistema.services;

import java.util.List;

import bo.gob.presidencia.registrarSistema.entities.Menu;
import bo.gob.presidencia.registrarSistema.entities.SubMenu;

public interface ISubMenuService {
    
    public List<SubMenu> findAll();

    public SubMenu findById(Long id);

    public SubMenu save(SubMenu submenu);

    public void delete(Long id);

    public List<SubMenu> findSubMenuMenu(Long idrol, Long idmenu);

    public List<SubMenu> subMenuSinAsignar(Long idrol, Long idmenu);

    public List<SubMenu> subMenuAsignados(Long idrol, Long idmenu);
    
    public List<SubMenu> subMenuUsuario(Long idusuario,String sigla, Long idmenu);
}