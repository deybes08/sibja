package bo.gob.bja.registrarSistema.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.registrarSistema.entities.Provincia;

public interface IProvinciaDao extends JpaRepository<Provincia, Long>{
    
}
