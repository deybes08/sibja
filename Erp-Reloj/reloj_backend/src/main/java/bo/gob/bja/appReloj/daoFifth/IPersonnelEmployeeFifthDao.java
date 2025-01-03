package bo.gob.bja.appReloj.daoFifth;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesFifth.PersonnelEmployeeFifth;

public interface IPersonnelEmployeeFifthDao extends JpaRepository<PersonnelEmployeeFifth, Long>{
    
    @Query(value = "select * \n"
            + "from public.personnel_employee pe \n"
            + "where pe.verificado = false", nativeQuery = true)
    public List<PersonnelEmployeeFifth> listaPersonalSinValidar();
}
