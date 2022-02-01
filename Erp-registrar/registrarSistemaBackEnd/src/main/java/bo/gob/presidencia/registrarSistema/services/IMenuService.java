package bo.gob.presidencia.registrarSistema.services;

import java.util.List;

import bo.gob.presidencia.registrarSistema.entities.Menu;
import bo.gob.presidencia.registrarSistema.entities.Sistema;

public interface IMenuService {
    
    public List<Menu> findAll();

    public Menu findById(Long id);

    public Menu save(Menu menu);

    public void delete(Long id);

    public List<Menu> findMenu(Long idrol);
    
    public List<Menu> findByTitle(String title);

    public List<Menu> findMenuUsuario(Long idusuario,String sigla );

    public List<Menu> findBySistema(Sistema sistema);

    public List<Menu> findBySistemaAndEstadoTrue(Sistema sistema);
}