package bo.gob.bja.registrarSistema.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.registrarSistema.entities.AsignacionRedsaludCentrosalud;

public interface IAsignacionRedsaludCentrosaludDao extends JpaRepository<AsignacionRedsaludCentrosalud, Long> {
    
}
