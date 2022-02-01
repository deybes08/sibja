package bo.gob.presidencia.registrarSistema.dao;

import bo.gob.presidencia.registrarSistema.entities.Persona;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * IPersonaDao
 */
public interface IPersonaBaseDao<T extends Persona> extends JpaRepository<T, Long> {

    
}