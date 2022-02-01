package bo.gob.presidencia.registrarSistema.services;

import java.util.List;

import bo.gob.presidencia.registrarSistema.entities.Sistema;

public interface ISistemaService {

    public List<Sistema> findAll();

    public Sistema findById(Long id);

    public Sistema save(Sistema rol);

    public void delete(Long id);

    public List<Sistema> findByUsuario(Long idusuario);
    
    public List<Sistema> findByActivoTrue();
} 