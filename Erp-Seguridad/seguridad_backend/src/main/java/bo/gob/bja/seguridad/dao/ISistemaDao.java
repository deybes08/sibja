package bo.gob.bja.seguridad.dao;

import org.springframework.data.repository.CrudRepository;

import bo.gob.bja.seguridad.entities.Sistema;

public interface ISistemaDao extends CrudRepository<Sistema, Long> {

    Sistema findByClientId(String cliente);

    Sistema findBySigla(String sigla);
    
}