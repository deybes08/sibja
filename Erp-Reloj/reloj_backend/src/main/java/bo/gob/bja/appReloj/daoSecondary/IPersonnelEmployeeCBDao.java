package bo.gob.bja.appReloj.daoSecondary;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeCB;

public interface IPersonnelEmployeeCBDao extends JpaRepository<PersonnelEmployeeCB, Long>{
    
}
