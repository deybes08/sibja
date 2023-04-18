package bo.gob.bja.registrarSistema.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.registrarSistema.entities.AsignacionRedsaludMunicipio;
import bo.gob.bja.registrarSistema.entities.RedSalud;

public interface IAsignacionRedsaludMunicipioDao extends JpaRepository<AsignacionRedsaludMunicipio, Long> {
    
    List<AsignacionRedsaludMunicipio> findByRedSalud(RedSalud redSalud);
}
