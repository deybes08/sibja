package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Provincia;

public interface IProvinciaDao extends JpaRepository<Provincia, Long>{
    
    @Query(value = "select p.Id, p.Codigo, p.Descripcion, p.IdDepartamento \n"
    		+ "from BJACENTRAL.dbo.Provincias p\n"
    		+ "inner join BJACENTRAL.dbo.Departamentos d on d.id = p.IdDepartamento  \n"
    		+ "where d.Codigo = :codigoDepartamento", nativeQuery = true)
    List<Provincia> listProvinciasByDepartamento(String codigoDepartamento);
}
