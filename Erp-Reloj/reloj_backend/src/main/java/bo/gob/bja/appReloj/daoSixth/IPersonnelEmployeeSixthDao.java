package bo.gob.bja.appReloj.daoSixth;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSixth.PersonnelEmployeeSixth;

public interface IPersonnelEmployeeSixthDao extends JpaRepository<PersonnelEmployeeSixth, Long>{
    
    @Query(value = "select * \n"
            + "from public.personnel_employee pe \n"
            + "where pe.verificado = false", nativeQuery = true)
    public List<PersonnelEmployeeSixth> listaPersonalSinValidar();
}
