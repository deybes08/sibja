package bo.gob.bja.appReloj.daoSecondary;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeSp;

public interface IPersonnelEmployeeSpDao extends JpaRepository<PersonnelEmployeeSp, Long>{
    
}
