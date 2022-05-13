package bo.gob.bja.pbjaGerencial.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.pbjaGerencial.entitiesSecondary.Provincia;

public interface IProvinciaDao extends JpaRepository<Provincia, Long>{
    
    @Query(value = "select Id, Codigo, Descripcion, IdDepartamento \n"
    + "from Provincias \n"
    + "where IdDepartamento=:IdDepartamento", nativeQuery = true)
    List<Provincia> listProvinciasByDepartamento(Long IdDepartamento);
}
