package bo.gob.bja.appReloj.daoThird;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesThird.PersonnelEmployeeThird;

public interface IPersonnelEmployeeThirdDao extends JpaRepository<PersonnelEmployeeThird, Long>{

    @Query(value = "select * \n"
            + "from public.personnel_employee pe \n"
            + "where pe.verificado = false", nativeQuery = true)
    public List<PersonnelEmployeeThird> listaPersonalSinValidar();
}
