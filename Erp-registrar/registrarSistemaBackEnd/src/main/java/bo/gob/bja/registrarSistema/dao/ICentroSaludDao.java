package bo.gob.bja.registrarSistema.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.registrarSistema.entities.CentroSalud;

public interface ICentroSaludDao extends JpaRepository<CentroSalud, Long>{
    
}
