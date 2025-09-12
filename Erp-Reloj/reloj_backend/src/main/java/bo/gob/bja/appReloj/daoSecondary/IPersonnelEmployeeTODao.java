package bo.gob.bja.appReloj.daoSecondary;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import bo.gob.bja.appReloj.entitiesSecondary.PersonnelEmployeeTO;

public interface IPersonnelEmployeeTODao extends JpaRepository<PersonnelEmployeeTO, Long> {

    @Query(value = "select pe.* \n"
            + "from public.personnel_employee_to pe \n"
            + "inner join public.asignacion_hora_to ah on ah.emp_id = pe.id \n"
            + "where CURRENT_DATE >= ah.fecha_fin \n"
            + "union \n"
            + "select pe.* \n"
            + "from public.personnel_employee_to pe \n"
            + "where not exists (select * \n"
            + "					from public.asignacion_hora_to ah \n"
            + "					where ah.emp_id = pe.id)", nativeQuery = true)
    List<PersonnelEmployeeTO> personasDisponiblesAsignacionTO();

    @Query(value = "select pe.* \n"
            + "from public.personnel_employee_to pe \n"
            + "inner join public.asignacion_hora_to ah on ah.emp_id = pe.id \n"
            + "where CURRENT_DATE <= ah.fecha_fin", nativeQuery = true)
    List<PersonnelEmployeeTO> personasHorarioAsignadoTO();
}
