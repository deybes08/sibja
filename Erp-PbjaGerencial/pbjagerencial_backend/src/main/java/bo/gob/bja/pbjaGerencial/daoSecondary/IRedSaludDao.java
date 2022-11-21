package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.RedSalud;

public interface IRedSaludDao extends JpaRepository<RedSalud, Long> {
    
    @Query(value = "select r.Id, r.EstadoRegistro, r.Codigo, r.Nombre, r.IdDepartamento \n"
    		+ "from BJACENTRAL.dbo.RedesSalud r\n"
    		+ "inner join BJACENTRAL.dbo.Departamentos d on d.id = r.IdDepartamento  \n"
    		+ "where d.Codigo = :codigoDepartamento\n"
    		+ "and r.EstadoRegistro <> 2", nativeQuery = true)
    List<RedSalud> listRedSaludByDepartamento(String codigoDepartamento);
}
