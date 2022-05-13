package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.CentroSalud;

public interface ICentroSaludDao extends JpaRepository<CentroSalud, Long> {
    
    @Query(value = "select Id, Codigo, Nombre, IdMunicipio, IdRedSalud \n"
    + "from EstablecimientosSalud \n"
    + "where IdMunicipio = :IdMunicipio and IdRedSalud = :IdRedSalud \n"
    + "and EstadoRegistro <> 2", nativeQuery = true)
    List<CentroSalud> listCentroSaludByIdMunicipioAndIdRedSalud(Long IdMunicipio, Long IdRedSalud);
    
    @Query(value = "select Id, Codigo, Nombre, IdMunicipio, IdRedSalud \n"
    + "from EstablecimientosSalud \n"
    + "where IdRedSalud = :IdRedSalud \n"
    + "and EstadoRegistro <> 2", nativeQuery = true)
    List<CentroSalud> listCentroSaludByIdRedSalud(Long IdRedSalud);
}
