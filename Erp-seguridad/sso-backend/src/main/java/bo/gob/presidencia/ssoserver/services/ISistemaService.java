package bo.gob.presidencia.ssoserver.services;

import java.util.List;

import bo.gob.presidencia.ssoserver.entities.Sistema;

public interface ISistemaService {

    public List<Sistema> findAll();

    public Sistema findById(Long id);

    public Sistema save(Sistema rol);

    public void delete(Long id);

    public Sistema findByClienteid(String cliente);
    
    public Sistema findBySigla(String sigla);
} 