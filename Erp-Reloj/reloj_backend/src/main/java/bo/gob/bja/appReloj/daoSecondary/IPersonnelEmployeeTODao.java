package bo.gob.bja.appReloj.daoSecondary;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeTO;

public interface IPersonnelEmployeeTODao extends JpaRepository<PersonnelEmployeeTO, Long>{
    
}
