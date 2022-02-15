package bo.gob.bja.registrarSistema.dao;

import bo.gob.bja.registrarSistema.entities.Persona;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * IPersonaDao
 */
public interface IPersonaBaseDao<T extends Persona> extends JpaRepository<T, Long> {

    
}