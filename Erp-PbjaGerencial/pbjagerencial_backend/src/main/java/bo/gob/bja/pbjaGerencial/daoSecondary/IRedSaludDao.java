package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.RedSalud;

public interface IRedSaludDao extends JpaRepository<RedSalud, Long> {
    
    @Query(value = "select Id, EstadoRegistro, Codigo, Nombre, IdDepartamento \n"
    + "from RedesSalud \n"
    + "where IdDepartamento = :IdDepartamento \n"
    + "and EstadoRegistro <> 2", nativeQuery = true)
    List<RedSalud> listRedSaludByDepartamento(Long IdDepartamento);
}
