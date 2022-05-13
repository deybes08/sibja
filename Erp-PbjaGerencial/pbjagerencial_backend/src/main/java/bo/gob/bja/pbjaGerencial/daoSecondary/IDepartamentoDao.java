package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Departamento;

public interface IDepartamentoDao extends JpaRepository<Departamento, Long> {
    
    @Query(value = "select Id, Codigo, Descripcion \n"
    + "from Departamentos \n"
    + "where Id <> 1 and Id <> 2", nativeQuery = true)
    List<Departamento> listDepartamentos(); 
}
