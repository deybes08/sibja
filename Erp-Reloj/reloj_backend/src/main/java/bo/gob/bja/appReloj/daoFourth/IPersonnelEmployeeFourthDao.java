package bo.gob.bja.appReloj.daoFourth;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesFourth.PersonnelEmployeeFourth;

public interface IPersonnelEmployeeFourthDao extends JpaRepository<PersonnelEmployeeFourth, Long> {
    
    @Query(value = "select * \n"
            + "from public.personnel_employee pe \n"
            + "where pe.verificado = false", nativeQuery = true)
    public List<PersonnelEmployeeFourth> listaPersonalSinValidar();
}
