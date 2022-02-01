package bo.gob.presidencia.ssoserver.dao;

import bo.gob.presidencia.ssoserver.entities.Sistema;

import org.springframework.data.repository.CrudRepository;

public interface ISistemaDao extends CrudRepository<Sistema, Long> {

    Sistema findByClientId(String cliente);

    Sistema findBySigla(String sigla);
    
}