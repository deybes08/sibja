package bo.gob.bja.servicios.dao;

import org.springframework.data.repository.CrudRepository;

import bo.gob.bja.servicios.entities.Sistema;

public interface ISistemaDao extends CrudRepository<Sistema, Long> {

    Sistema findByClientId(String cliente);

    Sistema findBySigla(String sigla);
    
}