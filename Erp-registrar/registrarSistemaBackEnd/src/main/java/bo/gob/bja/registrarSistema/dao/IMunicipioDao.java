package bo.gob.bja.registrarSistema.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.registrarSistema.entities.Municipio;

public interface IMunicipioDao extends JpaRepository<Municipio, Long>{
    
}
