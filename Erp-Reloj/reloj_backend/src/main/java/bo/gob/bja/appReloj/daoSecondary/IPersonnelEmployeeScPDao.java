package bo.gob.bja.appReloj.daoSecondary;

import org.springframework.data.jpa.repository.JpaRepository;

import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeScP;

public interface IPersonnelEmployeeScPDao extends JpaRepository<PersonnelEmployeeScP, Long>{
    
}
